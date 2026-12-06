package com.hms.pages.patients;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object encapsulating UI locators and user interactions for PatientsPage.
 */
public class PatientsPage extends BasePage {

    private final By nameField = By.cssSelector("input[placeholder='John Doe']");
    private final By emailField = By.cssSelector("input[placeholder='john@example.com']");
    private final By phoneField = By.cssSelector("input[placeholder='+91 98765 43210']");
    private final By dobField = By.cssSelector("input[type='date']");
    private final By createButton = By.cssSelector("form button");
    private final By tableRows = By.cssSelector("tbody tr");

    public PatientsPage(WebDriver driver) {
        super(driver);
    }

    public void enterName(String name) {
        type(nameField, name);
    }

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPhone(String phone) {
        type(phoneField, phone);
    }

    /** Accepts ISO format yyyy-MM-dd (e.g. "1990-08-20") via React-compatible setter. */
    public void enterDob(String isoDob) {
        setValueViaJs(dobField, isoDob);
    }

    public void clickCreate() {
        safeClick(createButton);
    }

    public void createPatient(String name, String email, String phone, String isoDob) {
        enterName(name);
        enterEmail(email);
        enterPhone(phone);
        enterDob(isoDob);
        clickCreate();
    }

    public int getRowCount() {
        return driver.findElements(tableRows).size();
    }

    public boolean isPatientInTable(String name, String email, String phone) {
        By row = By.xpath("//tr[td[normalize-space()=" + xp(name)
                + "] and td[normalize-space()=" + xp(email)
                + "] and td[normalize-space()=" + xp(phone) + "]]");
        return isDisplayed(row);
    }
}
