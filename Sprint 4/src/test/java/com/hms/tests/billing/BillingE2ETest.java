package com.hms.tests.billing;

import com.hms.base.AdminBaseTest;
import com.hms.pages.billing.BillingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BillingE2ETest extends AdminBaseTest {

    private String unique(String prefix) {
        return prefix + " " + System.currentTimeMillis();
    }

    // E2E-01 (Positive): create an invoice, load it, pay it.
    // Based on manual TC-01, TC-24, TC-33, TC-34.
    @Test(description = "E2E-01 Positive: create invoice, load it and pay it")
    public void verifyCreateLoadAndPayInvoice() {

        dashboardPage.openBilling();
        BillingPage billingPage = new BillingPage(driver);

        String description = unique("general checkup");

        billingPage.createInvoice("sara", "5000", description);

        Assert.assertTrue(
                billingPage.isSuccessMessageDisplayed(),
                "Success message was not shown after creating the invoice!"
        );

        billingPage.loadInvoicesFor("sara");

        Assert.assertTrue(
                billingPage.waitForInvoiceRow(description),
                "Created invoice was not listed after Load Invoices!"
        );

        Assert.assertEquals(
                billingPage.getInvoiceAmount(description),
                "Rs 5000",
                "Invoice amount is not correct!"
        );

        Assert.assertEquals(
                billingPage.getInvoiceStatus(description),
                "UNPAID",
                "New invoice should be UNPAID!"
        );

        Assert.assertTrue(
                billingPage.isPayButtonDisplayed(description),
                "Pay button is not displayed for the UNPAID invoice!"
        );

        billingPage.clickPay(description);

        Assert.assertTrue(
                billingPage.waitForInvoiceStatus(description, "PAID"),
                "Invoice status did not change to PAID!"
        );

        Assert.assertEquals(
                billingPage.getInvoiceActions(description),
                "-",
                "Pay button should be removed after payment!"
        );

        billingPage.loadInvoicesFor("sara");

        Assert.assertTrue(
                billingPage.waitForInvoiceStatus(description, "PAID"),
                "Invoice is not PAID after reloading the invoices!"
        );

        System.out.println("E2E-01 create, load and pay invoice successful!");
    }

    // E2E-02 (Negative): invalid invoices are not saved.
    // Based on manual TC-08, TC-11, TC-12.
    @Test(description = "E2E-02 Negative: invalid invoices are not saved")
    public void verifyInvalidInvoicesAreNotSaved() {

        dashboardPage.openBilling();
        BillingPage billingPage = new BillingPage(driver);

        String rejectedDescription = unique("E2E invalid");
        String controlDescription = unique("E2E control");

        // 1) Empty form: the browser must block the submission
        billingPage.clickCreateInvoice();

        Assert.assertFalse(
                billingPage.isCreateFormValid(),
                "Empty form should be blocked!"
        );

        Assert.assertFalse(
                billingPage.getPatientValidationMessage().isEmpty(),
                "Patient is required but no validation message was shown!"
        );

        // 2) Negative amount
        billingPage.createInvoice("manal", "-500", rejectedDescription);

        // 3) Zero amount
        billingPage.createInvoice("manal", "0", rejectedDescription);

        // 4) Control invoice: proves the system still works and that the
        //    requests above were already processed before we check the list
        billingPage.createInvoice("manal", "100", controlDescription);

        Assert.assertTrue(
                billingPage.isSuccessMessageDisplayed(),
                "Success message was not shown for the valid control invoice!"
        );

        billingPage.loadInvoicesFor("manal");

        Assert.assertTrue(
                billingPage.waitForInvoiceRow(controlDescription),
                "Control invoice was not listed after Load Invoices!"
        );

        Assert.assertEquals(
                billingPage.countInvoicesWithDescription(rejectedDescription),
                0,
                "An invoice with a negative or zero amount was saved!"
        );

        Assert.assertEquals(
                billingPage.countInvoicesWithDescription(controlDescription),
                1,
                "Control invoice should be listed exactly once!"
        );

        System.out.println("E2E-02 invalid invoices were not saved!");
    }

    // E2E-03 (Edge): minimum amount, Arabic description, double-click on Create Invoice.
    // Based on manual TC-07, TC-19, TC-20.
    @Test(description = "E2E-03 Edge: minimum amount and Arabic description")
    public void verifyMinimumAmountAndArabicDescription() {

        dashboardPage.openBilling();
        BillingPage billingPage = new BillingPage(driver);

        String description = unique("عمليه");

        billingPage.selectPatientForInvoice("sara");
        billingPage.enterAmount("0.01");
        billingPage.enterDescription(description);
        billingPage.clickCreateInvoice();
        Assert.assertTrue(
                billingPage.isSuccessMessageDisplayed(),
                "Success message was not shown after creating the invoice!"
        );

        billingPage.loadInvoicesFor("sara");

        // The row is found by the exact Arabic text, so a match means
        // the description was saved and displayed without garbled characters.
        Assert.assertTrue(
                billingPage.waitForInvoiceRow(description),
                "Invoice with the Arabic description was not listed!"
        );

        Assert.assertEquals(
                billingPage.countInvoicesWithDescription(description),
                1,
                "Double-click created duplicate invoices!"
        );

        Assert.assertEquals(
                billingPage.getInvoiceAmount(description),
                "Rs 0.01",
                "Minimum amount is not displayed correctly!"
        );

        Assert.assertEquals(
                billingPage.getInvoiceStatus(description),
                "UNPAID",
                "New invoice should be UNPAID!"
        );

        // Reload once more to catch a late duplicate
        billingPage.loadInvoicesFor("sara");

        Assert.assertTrue(
                billingPage.waitForInvoiceRow(description),
                "Invoice disappeared after reloading!"
        );

        Assert.assertEquals(
                billingPage.countInvoicesWithDescription(description),
                1,
                "Double-click created duplicate invoices (after reload)!"
        );

        billingPage.clickPay(description);

        Assert.assertTrue(
                billingPage.waitForInvoiceStatus(description, "PAID"),
                "Invoice status did not change to PAID!"
        );

        System.out.println("E2E-03 edge scenario successful!");
    }
}