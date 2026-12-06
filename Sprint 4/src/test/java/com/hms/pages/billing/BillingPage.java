package com.hms.pages.billing;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class BillingPage extends BasePage {

    // The page has no ids, so each card is found by its heading text.
    private static final String CREATE_PANEL =
            "//article[.//h3[normalize-space()='Create Invoice']]";
    private static final String INVOICES_PANEL =
            "//article[.//h3[normalize-space()='Invoices by Patient']]";

    // Create Invoice locators
    private final By createPatientSelect =
            By.xpath(CREATE_PANEL + "//label[starts-with(normalize-space(),'Patient')]//select");

    private final By amountInput =
            By.xpath(CREATE_PANEL + "//label[starts-with(normalize-space(),'Amount')]//input");

    private final By descriptionInput =
            By.xpath(CREATE_PANEL + "//label[starts-with(normalize-space(),'Description')]//input");

    private final By createInvoiceButton =
            By.xpath(CREATE_PANEL + "//form//button[normalize-space()='Create Invoice']");

    // Invoices by Patient locators
    private final By invoicesPatientSelect =
            By.xpath(INVOICES_PANEL + "//label[starts-with(normalize-space(),'Patient')]//select");

    private final By loadInvoicesButton =
            By.xpath(INVOICES_PANEL + "//button[normalize-space()='Load Invoices']");

    // Success toast shown after creating an invoice:
    // <div class="toast">Invoice created successfully</div>
    private final By successMessage = By.xpath(
            "//div[contains(concat(' ', normalize-space(@class), ' '), ' toast ')]"
                    + "[contains(normalize-space(.), 'Invoice created successfully')]");

    // Constructor
    public BillingPage(WebDriver driver) {
        super(driver);
    }

    // Create Invoice actions
    public void selectPatientForInvoice(String patientName) {
        new Select(waitForVisibility(createPatientSelect)).selectByVisibleText(patientName);
    }

    public void enterAmount(String amount) {
        type(amountInput, amount);
    }

    public void enterDescription(String description) {
        type(descriptionInput, description);
    }

    public void clickCreateInvoice() {
        click(createInvoiceButton);
    }

    public void doubleClickCreateInvoice() {
        WebElement button =
                wait.until(ExpectedConditions.elementToBeClickable(createInvoiceButton));
        new Actions(driver).doubleClick(button).perform();
    }

    public void createInvoice(String patientName, String amount, String description) {
        selectPatientForInvoice(patientName);
        enterAmount(amount);
        enterDescription(description);
        clickCreateInvoice();
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return waitForVisibility(successMessage).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    // Form validation (browser built-in "required" validation)
    public boolean isCreateFormValid() {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].form.checkValidity();",
                waitForVisibility(createInvoiceButton));
    }

    public String getPatientValidationMessage() {
        return String.valueOf(((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;",
                waitForVisibility(createPatientSelect)));
    }

    // Invoices by Patient actions
    public void loadInvoicesFor(String patientName) {
        new Select(waitForVisibility(invoicesPatientSelect)).selectByVisibleText(patientName);
        click(loadInvoicesButton);
    }

    // Invoice row helpers (the row is found by its unique description)
    private String invoiceRowXpath(String description) {
        return INVOICES_PANEL + "//tbody/tr[count(td)=6][td[5][normalize-space()="
                + xpathLiteral(description) + "]]";
    }

    private By invoiceRow(String description) {
        return By.xpath(invoiceRowXpath(description));
    }

    private String xpathLiteral(String value) {
        if (!value.contains("'")) {
            return "'" + value + "'";
        }
        return "concat('" + value.replace("'", "',\"'\",'") + "')";
    }

    public boolean waitForInvoiceRow(String description) {
        try {
            return waitForVisibility(invoiceRow(description)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public int countInvoicesWithDescription(String description) {
        return driver.findElements(invoiceRow(description)).size();
    }

    public String getInvoiceAmount(String description) {
        return getText(By.xpath(invoiceRowXpath(description) + "/td[2]"));
    }

    public String getInvoiceStatus(String description) {
        return getText(By.xpath(invoiceRowXpath(description) + "/td[4]"));
    }

    public String getInvoiceActions(String description) {
        return getText(By.xpath(invoiceRowXpath(description) + "/td[6]"));
    }

    public boolean isPayButtonDisplayed(String description) {
        return !driver.findElements(By.xpath(
                invoiceRowXpath(description) + "/td[6]//button[normalize-space()='Pay']")).isEmpty();
    }

    public void clickPay(String description) {
        click(By.xpath(invoiceRowXpath(description) + "/td[6]//button[normalize-space()='Pay']"));
    }

    public boolean waitForInvoiceStatus(String description, String expectedStatus) {
        try {
            return wait.until(ExpectedConditions.textToBe(
                    By.xpath(invoiceRowXpath(description) + "/td[4]"), expectedStatus));
        } catch (TimeoutException e) {
            return false;
        }
    }
}