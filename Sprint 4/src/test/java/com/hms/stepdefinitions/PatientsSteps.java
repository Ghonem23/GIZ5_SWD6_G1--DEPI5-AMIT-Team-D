package com.hms.stepdefinitions;

import com.hms.driver.DriverFactory;
import com.hms.pages.patients.PatientsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Cucumber step definitions mapping Gherkin scenarios for PatientsSteps.
 */
public class PatientsSteps {

    private final TestContext context;

    public PatientsSteps(TestContext context) {
        this.context = context;
    }

    private PatientsPage page() {
        return new PatientsPage(DriverFactory.getDriver());
    }

    @When("the administrator creates a patient named {string} with phone {string} and date of birth {string}")
    public void createPatient(String name, String phone, String dob) {
        context.generatedEmail = "patient." + System.currentTimeMillis() + "@example.com";
        page().createPatient(name, context.generatedEmail, phone, dob);
    }

    @When("the administrator submits the patient form without a name using phone {string} and date of birth {string}")
    public void submitEmptyNamePatient(String phone, String dob) {
        PatientsPage patientsPage = page();
        context.initialRowCount = patientsPage.getRowCount();
        patientsPage.enterEmail("empty." + System.currentTimeMillis() + "@example.com");
        patientsPage.enterPhone(phone);
        patientsPage.enterDob(dob);
        patientsPage.clickCreate();
    }

    @Then("the patient {string} with phone {string} should appear in the patients table")
    public void verifyPatientInTable(String name, String phone) {
        Assert.assertTrue(page().isPatientInTable(name, context.generatedEmail, phone),
                "Patient should appear in the table");
    }

    @Then("no new patient row should be added to the table")
    public void verifyNoNewPatientRow() {
        Assert.assertEquals(page().getRowCount(), context.initialRowCount, "No patient should be added");
    }
}
