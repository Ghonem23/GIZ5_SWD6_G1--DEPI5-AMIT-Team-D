package com.hms.stepdefinitions;

import com.hms.driver.DriverFactory;
import com.hms.pages.doctors.DoctorsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.util.UUID;

/**
 * Cucumber step definitions mapping Gherkin scenarios for DoctorsSteps.
 */
public class DoctorsSteps {

    private final TestContext context;

    public DoctorsSteps(TestContext context) {
        this.context = context;
    }

    private DoctorsPage page() {
        return new DoctorsPage(DriverFactory.getDriver());
    }

    @Given("a doctor named {string} specialized in {string} exists with a unique email")
    public void aDoctorExistsWithAUniqueEmail(String name, String specialization) {
        context.generatedName = name;
        context.generatedSpecialization = specialization;
        context.generatedEmail = "doctor." + UUID.randomUUID() + "@example.com";
        page().addDoctor(name, specialization, context.generatedEmail);
        page().waitForDoctor(context.generatedEmail);
    }

    @When("the administrator adds a doctor named {string} specialized in {string} with a unique email")
    public void theAdministratorAddsADoctor(String name, String specialization) {
        aDoctorExistsWithAUniqueEmail(name, specialization);
    }

    @When("the administrator attempts to add another doctor {string} specialized in {string} with the same email")
    public void theAdministratorAttemptsDuplicateDoctor(String name, String specialization) {
        page().addDoctor(name, specialization, context.generatedEmail);
    }

    @When("the administrator fills the doctor form for {string} specialized in {string} and double-clicks Create Doctor")
    public void theAdministratorDoubleClicksCreateDoctor(String name, String specialization) {
        context.generatedName = name;
        context.generatedSpecialization = specialization;
        context.generatedEmail = "doctor." + UUID.randomUUID() + "@example.com";
        page().fillDoctorForm(name, specialization, context.generatedEmail);
        page().doubleClickCreateDoctor();
    }

    @Then("the doctor should appear once in the directory and persist after refresh")
    public void theDoctorShouldAppearOnceAndPersist() {
        DoctorsPage doctorsPage = page();
        doctorsPage.waitForDoctor(context.generatedEmail);
        Assert.assertEquals(doctorsPage.countDoctorsByEmail(context.generatedEmail), 1);
        Assert.assertEquals(doctorsPage.getDoctorName(context.generatedEmail), context.generatedName);
        Assert.assertEquals(doctorsPage.getDoctorSpecialization(context.generatedEmail), context.generatedSpecialization);

        DriverFactory.getDriver().navigate().refresh();
        context.dashboardPage.openDoctors();
        doctorsPage.waitForDoctor(context.generatedEmail);
        Assert.assertEquals(doctorsPage.countDoctorsByEmail(context.generatedEmail), 1);
    }

    @Then("a duplicate doctor email toast should be displayed and only the original doctor remains")
    public void duplicateToastDisplayedAndOriginalRemains() {
        DoctorsPage doctorsPage = page();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(doctorsPage.isDuplicateEmailMessageDisplayed(),
                "Expected message: Doctor email already exists");

        DriverFactory.getDriver().navigate().refresh();
        context.dashboardPage.openDoctors();
        doctorsPage.waitForDoctor(context.generatedEmail);

        softAssert.assertEquals(doctorsPage.countDoctorsByEmail(context.generatedEmail), 1);
        softAssert.assertEquals(doctorsPage.getDoctorName(context.generatedEmail), context.generatedName);
        softAssert.assertEquals(doctorsPage.getDoctorSpecialization(context.generatedEmail), context.generatedSpecialization);
        softAssert.assertAll();
    }
}
