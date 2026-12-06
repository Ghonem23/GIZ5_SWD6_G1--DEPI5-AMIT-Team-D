package com.hms.stepdefinitions;

import com.hms.driver.DriverFactory;
import com.hms.pages.admissions.AdmissionsPage;
import com.hms.pages.admissions.AdmissionsPage.AdmissionRow;
import com.hms.pages.admissions.PatientSetupPage;
import com.hms.utils.admissions.AdmissionTestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Cucumber step definitions for Patient Admissions and Discharge workflows.
 */
public class AdmissionsSteps {

    private final TestContext context;
    private String lastLongWard;

    public AdmissionsSteps(TestContext context) {
        this.context = context;
    }

    private AdmissionsPage admissionsPage() {
        return new AdmissionsPage(DriverFactory.getDriver());
    }

    /** Registers a standard test patient prior to executing admission scenarios. */
    @Given("a new test patient is registered for admissions")
    public void registerTestPatient() {
        context.activePatient = AdmissionTestData.newPatient("Auto");
        context.dashboardPage.openPatients();
        PatientSetupPage setup = new PatientSetupPage(DriverFactory.getDriver());
        setup.registerPatient(context.activePatient);
        setup.waitForToast("Patient created successfully");
        setup.waitUntilPatientListed(context.activePatient.fullName());
        context.dashboardPage.openAdmissions();
    }

    /** Registers a patient with special characters in their full name for boundary testing. */
    @Given("a new test patient with special characters in their name is registered")
    public void registerSpecialCharPatient() {
        context.activePatient = AdmissionTestData.newPatientWithSpecialCharacters();
        context.dashboardPage.openPatients();
        PatientSetupPage setup = new PatientSetupPage(DriverFactory.getDriver());
        setup.registerPatient(context.activePatient);
        setup.waitForToast("Patient created successfully");
        setup.waitUntilPatientListed(context.activePatient.fullName());
        context.dashboardPage.openAdmissions();
    }

    /** Admits the active patient to the specified ward with a clinical reason. */
    @When("the administrator admits the patient to ward {string} for {string}")
    public void admitPatient(String ward, String reason) {
        AdmissionsPage page = admissionsPage();
        page.admitPatient(context.activePatient.fullName(), AdmissionTestData.newAdmission(ward, reason));
        page.waitForToast("Patient admitted successfully");
    }

    /** Attempts a duplicate admission for a patient who is already admitted. */
    @When("the administrator attempts to admit the same patient again to ward {string}")
    public void attemptDuplicateAdmission(String ward) {
        admissionsPage().admitPatient(
                context.activePatient.fullName(), AdmissionTestData.newAdmission(ward, "Duplicate"));
    }

    /** Clears the admission form, verifies invalid state, and triggers submission. */
    @When("the administrator clears and submits an empty admission form")
    public void clearAndSubmitEmptyForm() {
        AdmissionsPage page = admissionsPage();
        page.clearAdmissionForm();
        page.waitForToastToDisappear();
        Assert.assertFalse(page.isAdmissionFormValid(), "Empty admit form must be invalid");
        page.submitAdmission();
    }

    /** Attempts to admit the active patient using a whitespace-only ward value. */
    @When("the administrator attempts to admit the patient to a whitespace-only ward")
    public void admitWhitespaceWard() {
        admissionsPage().admitPatient(
                context.activePatient.fullName(), AdmissionTestData.newAdmission("   ", "Edge case"));
    }

    /** Admits the active patient to a ward name at the 255-character maximum boundary. */
    @When("the administrator admits the patient to a 255-character ward")
    public void admit255CharWard() {
        lastLongWard = "W".repeat(255);
        AdmissionsPage page = admissionsPage();
        page.admitPatient(
                context.activePatient.fullName(), AdmissionTestData.newAdmission(lastLongWard, "Boundary"));
        page.waitForToast("Patient admitted successfully");
    }

    /** Discharges the currently active admission record. */
    @When("the administrator discharges the active admission")
    public void dischargeActiveAdmission() {
        AdmissionsPage page = admissionsPage();
        page.dischargeActiveAdmission();
        page.waitForToast("Action successful");
    }

    /** Re-admits a previously discharged patient into a new ward. */
    @When("the administrator re-admits the same patient to ward {string} for {string}")
    public void readmitPatient(String ward, String reason) {
        admitPatient(ward, reason);
    }

    /** Verifies the patient's admission record matches the expected ward and status. */
    @Then("the patient admission should appear in ward {string} with status {string}")
    public void verifyAdmissionRow(String ward, String status) {
        AdmissionsPage page = admissionsPage();
        page.loadAdmissionsFor(context.activePatient.fullName()).waitForRowCount(1);
        List<AdmissionRow> rows = page.getRows();
        Assert.assertEquals(rows.get(0).ward(), ward);
        Assert.assertEquals(rows.get(0).status(), status);
    }

    /** Verifies the admission status is updated to discharged and the discharge action is hidden. */
    @Then("the admission in ward {string} should have status {string}")
    public void verifyDischargedRow(String ward, String status) {
        AdmissionsPage page = admissionsPage();
        page.waitForRow(ward, status);
        Assert.assertFalse(page.isDischargeButtonPresent());
    }

    /** Verifies the login screen is displayed after administrator logout. */
    @Then("the login screen should be displayed")
    public void verifyLoginScreenDisplayed() {
        Assert.assertTrue(admissionsPage().isLoginScreenDisplayed(), "Login page should be shown after logout");
    }

    /** Asserts that an error toast containing the expected message appears. */
    @Then("an error toast containing {string} should be displayed")
    public void verifyErrorToast(String expected) {
        String toast = admissionsPage().waitForToast(expected);
        Assert.assertTrue(toast.contains(expected), "Actual toast: " + toast);
    }

    /** Verifies HTML5 validation prevented submission and no extra admission row was created. */
    @Then("the admission form should fail HTML5 validation and only {int} admission should exist")
    public void verifyHtml5FailureAndRowCount(int expectedCount) {
        AdmissionsPage page = admissionsPage();
        Assert.assertFalse(page.isToastShownWithin(2));
        page.loadAdmissionsFor(context.activePatient.fullName()).waitForRowCount(expectedCount);
    }

    /** Asserts that a validation toast containing the expected constraint message appears. */
    @Then("a validation toast containing {string} should be displayed")
    public void verifyValidationToast(String expected) {
        String toast = admissionsPage().waitForToast(expected);
        Assert.assertTrue(toast.contains(expected), "Actual toast: " + toast);
    }

    /** Verifies the 255-character ward admission is stored and displayed accurately. */
    @Then("the 255-character ward admission should be listed as {string}")
    public void verify255WardListed(String status) {
        AdmissionsPage page = admissionsPage();
        page.loadAdmissionsFor(context.activePatient.fullName()).waitForRowCount(1);
        AdmissionRow row = page.getRows().get(0);
        Assert.assertEquals(row.ward(), lastLongWard);
        Assert.assertEquals(row.status(), status);
    }

    /** Verifies both historical discharged and active admitted records appear in patient history. */
    @Then("the patient admission history should contain both {string} and {string} records")
    public void verifyHistoryBothStatuses(String status1, String status2) {
        AdmissionsPage page = admissionsPage();
        page.loadAdmissionsFor(context.activePatient.fullName()).waitForRowCount(2);
        Set<String> statuses = page.getRows().stream().map(AdmissionRow::status).collect(Collectors.toSet());
        Assert.assertEquals(statuses, Set.of(status1, status2));
    }
}
