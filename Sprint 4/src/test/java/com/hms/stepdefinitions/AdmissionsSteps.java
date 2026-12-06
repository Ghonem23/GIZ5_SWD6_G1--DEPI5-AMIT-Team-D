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

public class AdmissionsSteps {

    private final TestContext context;
    private String lastLongWard;

    public AdmissionsSteps(TestContext context) {
        this.context = context;
    }

    private AdmissionsPage admissionsPage() {
        return new AdmissionsPage(DriverFactory.getDriver());
    }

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

    @When("the administrator admits the patient to ward {string} for {string}")
    public void admitPatient(String ward, String reason) {
        AdmissionsPage page = admissionsPage();
        page.admitPatient(context.activePatient.fullName(), AdmissionTestData.newAdmission(ward, reason));
        page.waitForToast("Patient admitted successfully");
    }

    @When("the administrator attempts to admit the same patient again to ward {string}")
    public void attemptDuplicateAdmission(String ward) {
        admissionsPage().admitPatient(
                context.activePatient.fullName(), AdmissionTestData.newAdmission(ward, "Duplicate"));
    }

    @When("the administrator clears and submits an empty admission form")
    public void clearAndSubmitEmptyForm() {
        AdmissionsPage page = admissionsPage();
        page.clearAdmissionForm();
        page.waitForToastToDisappear();
        Assert.assertFalse(page.isAdmissionFormValid(), "Empty admit form must be invalid");
        page.submitAdmission();
    }

    @When("the administrator attempts to admit the patient to a whitespace-only ward")
    public void admitWhitespaceWard() {
        admissionsPage().admitPatient(
                context.activePatient.fullName(), AdmissionTestData.newAdmission("   ", "Edge case"));
    }

    @When("the administrator admits the patient to a 255-character ward")
    public void admit255CharWard() {
        lastLongWard = "W".repeat(255);
        AdmissionsPage page = admissionsPage();
        page.admitPatient(
                context.activePatient.fullName(), AdmissionTestData.newAdmission(lastLongWard, "Boundary"));
        page.waitForToast("Patient admitted successfully");
    }

    @When("the administrator discharges the active admission")
    public void dischargeActiveAdmission() {
        AdmissionsPage page = admissionsPage();
        page.dischargeActiveAdmission();
        page.waitForToast("Action successful");
    }

    @When("the administrator re-admits the same patient to ward {string} for {string}")
    public void readmitPatient(String ward, String reason) {
        admitPatient(ward, reason);
    }

    @Then("the patient admission should appear in ward {string} with status {string}")
    public void verifyAdmissionRow(String ward, String status) {
        AdmissionsPage page = admissionsPage();
        page.loadAdmissionsFor(context.activePatient.fullName()).waitForRowCount(1);
        List<AdmissionRow> rows = page.getRows();
        Assert.assertEquals(rows.get(0).ward(), ward);
        Assert.assertEquals(rows.get(0).status(), status);
    }

    @Then("the admission in ward {string} should have status {string}")
    public void verifyDischargedRow(String ward, String status) {
        AdmissionsPage page = admissionsPage();
        page.waitForRow(ward, status);
        Assert.assertFalse(page.isDischargeButtonPresent());
    }

    @Then("the login screen should be displayed")
    public void verifyLoginScreenDisplayed() {
        Assert.assertTrue(admissionsPage().isLoginScreenDisplayed(), "Login page should be shown after logout");
    }

    @Then("an error toast containing {string} should be displayed")
    public void verifyErrorToast(String expected) {
        String toast = admissionsPage().waitForToast(expected);
        Assert.assertTrue(toast.contains(expected), "Actual toast: " + toast);
    }

    @Then("the admission form should fail HTML5 validation and only {int} admission should exist")
    public void verifyHtml5FailureAndRowCount(int expectedCount) {
        AdmissionsPage page = admissionsPage();
        Assert.assertFalse(page.isToastShownWithin(2));
        page.loadAdmissionsFor(context.activePatient.fullName()).waitForRowCount(expectedCount);
    }

    @Then("a validation toast containing {string} should be displayed")
    public void verifyValidationToast(String expected) {
        String toast = admissionsPage().waitForToast(expected);
        Assert.assertTrue(toast.contains(expected), "Actual toast: " + toast);
    }

    @Then("the 255-character ward admission should be listed as {string}")
    public void verify255WardListed(String status) {
        AdmissionsPage page = admissionsPage();
        page.loadAdmissionsFor(context.activePatient.fullName()).waitForRowCount(1);
        AdmissionRow row = page.getRows().get(0);
        Assert.assertEquals(row.ward(), lastLongWard);
        Assert.assertEquals(row.status(), status);
    }

    @Then("the patient admission history should contain both {string} and {string} records")
    public void verifyHistoryBothStatuses(String status1, String status2) {
        AdmissionsPage page = admissionsPage();
        page.loadAdmissionsFor(context.activePatient.fullName()).waitForRowCount(2);
        Set<String> statuses = page.getRows().stream().map(AdmissionRow::status).collect(Collectors.toSet());
        Assert.assertEquals(statuses, Set.of(status1, status2));
    }
}