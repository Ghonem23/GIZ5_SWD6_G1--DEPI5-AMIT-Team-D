package com.hms.stepdefinitions;

import com.hms.driver.DriverFactory;
import com.hms.pages.admissions.PatientSetupPage;
import com.hms.pages.billing.BillingPage;
import com.hms.utils.admissions.AdmissionTestData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Cucumber step definitions mapping Gherkin scenarios for BillingSteps.
 */
public class BillingSteps {

    private final TestContext context;

    public BillingSteps(TestContext context) {
        this.context = context;
    }

    private BillingPage billingPage() {
        return new BillingPage(DriverFactory.getDriver());
    }

    @Given("a freshly registered patient is available for billing")
    public void registerBillingPatient() {
        context.activePatient = AdmissionTestData.newPatient("Billing");
        context.dashboardPage.openPatients();
        PatientSetupPage setup = new PatientSetupPage(DriverFactory.getDriver());
        setup.registerPatient(context.activePatient);
        setup.waitForToast("Patient created successfully");
        setup.waitUntilPatientListed(context.activePatient.fullName());
        context.dashboardPage.openBilling();
    }

    @When("the administrator creates an invoice of amount {string} with prefix {string} for that patient")
    public void createInvoice(String amount, String prefix) {
        context.activeInvoiceDescription = prefix + " " + System.currentTimeMillis();
        BillingPage page = billingPage();
        page.createInvoice(context.activePatient.fullName(), amount, context.activeInvoiceDescription);
        Assert.assertTrue(page.isSuccessMessageDisplayed(), "Invoice success toast not shown!");
    }

    @When("the administrator submits an empty invoice form")
    public void submitEmptyInvoiceForm() {
        billingPage().clickCreateInvoice();
    }

    @When("the administrator attempts invoices with amounts {string} and {string} alongside a valid control invoice of {string}")
    public void attemptInvalidAndControlInvoices(String negAmount, String zeroAmount, String validAmount) {
        BillingPage page = billingPage();
        String patientName = context.activePatient.fullName();
        context.rejectedInvoiceDescription = "E2E invalid " + System.currentTimeMillis();
        context.activeInvoiceDescription = "E2E control " + System.currentTimeMillis();

        page.createInvoice(patientName, negAmount, context.rejectedInvoiceDescription);
        page.createInvoice(patientName, zeroAmount, context.rejectedInvoiceDescription);
        page.createInvoice(patientName, validAmount, context.activeInvoiceDescription);
        Assert.assertTrue(page.isSuccessMessageDisplayed(), "Control invoice success toast not shown!");
    }

    @Then("the invoice should appear as {string} with amount {string}")
    public void verifyInvoiceUnpaid(String expectedStatus, String expectedAmount) {
        BillingPage page = billingPage();
        page.loadInvoicesFor(context.activePatient.fullName());
        Assert.assertTrue(page.waitForInvoiceRow(context.activeInvoiceDescription));
        Assert.assertEquals(page.getInvoiceAmount(context.activeInvoiceDescription), expectedAmount);
        Assert.assertEquals(page.getInvoiceStatus(context.activeInvoiceDescription), expectedStatus);
    }

    @When("the administrator pays the invoice")
    public void payInvoice() {
        billingPage().clickPay(context.activeInvoiceDescription);
    }

    @Then("the invoice status should change to {string} and persist after reload")
    public void verifyPaidAndPersists(String expectedStatus) {
        BillingPage page = billingPage();
        Assert.assertTrue(page.waitForInvoiceStatus(context.activeInvoiceDescription, expectedStatus));
        Assert.assertEquals(page.getInvoiceActions(context.activeInvoiceDescription), "-");
        page.loadInvoicesFor(context.activePatient.fullName());
        Assert.assertTrue(page.waitForInvoiceStatus(context.activeInvoiceDescription, expectedStatus));
    }

    @Then("the invoice form should be blocked by browser validation")
    public void verifyFormBlocked() {
        BillingPage page = billingPage();
        Assert.assertFalse(page.isCreateFormValid(), "Empty form should be blocked!");
        Assert.assertFalse(page.getPatientValidationMessage().isEmpty());
    }

    @Then("only the valid control invoice should be saved for that patient")
    public void verifyOnlyControlSaved() {
        BillingPage page = billingPage();
        page.loadInvoicesFor(context.activePatient.fullName());
        Assert.assertTrue(page.waitForInvoiceRow(context.activeInvoiceDescription));
        Assert.assertEquals(page.countInvoicesWithDescription(context.rejectedInvoiceDescription), 0);
        Assert.assertEquals(page.countInvoicesWithDescription(context.activeInvoiceDescription), 1);
    }

    @Then("the invoice should appear as {string} with amount {string} and can be paid")
    public void verifyEdgeInvoiceAndPay(String expectedStatus, String expectedAmount) {
        verifyInvoiceUnpaid(expectedStatus, expectedAmount);
        payInvoice();
        verifyPaidAndPersists("PAID");
    }
}
