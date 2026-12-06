
package com.hms.pages.doctors;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DoctorsPage extends BasePage {

    // ================= Locators =================

    private final By fullNameInput =
            By.cssSelector("input[placeholder='Dr. Smith']");

    private final By specializationInput =
            By.cssSelector("input[placeholder='Cardiology']");

    private final By emailInput =
            By.cssSelector("input[placeholder='smith@hospital.com']");

    private final By createDoctorButton =
            By.xpath("//button[normalize-space()='Create Doctor']");

    private final By doctorDirectory =
            By.xpath("//table[.//th[normalize-space()='Specialization']"
                    + " and .//th[normalize-space()='Email']]");

    private final By duplicateEmailMessage =
            By.xpath("//div[@class='toast' and "
                    + "normalize-space()='Doctor email already exists']");

    // ================= Constructor =================

    public DoctorsPage(WebDriver driver) {
        super(driver);
    }

    // ================= Form Actions =================

    public void fillDoctorForm(String fullName,
                               String specialization,
                               String email) {

        type(fullNameInput, fullName);
        type(specializationInput, specialization);
        type(emailInput, email);
    }

    public void clickCreateDoctor() {
        click(createDoctorButton);
    }

    public void addDoctor(String fullName,
                          String specialization,
                          String email) {

        fillDoctorForm(fullName, specialization, email);
        clickCreateDoctor();
    }

    public void doubleClickCreateDoctor() {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        createDoctorButton));

        new Actions(driver)
                .doubleClick(button)
                .perform();
    }

    // ================= Directory Actions =================

    private String doctorRowXPath(String email) {

        return "//table[.//th[normalize-space()='Specialization']"
                + " and .//th[normalize-space()='Email']]"
                + "//tr[td[4][normalize-space()='" + email + "']]";
    }

    private By doctorRowsByEmail(String email) {

        return By.xpath(doctorRowXPath(email));
    }

    private By doctorCellByEmail(String email, int column) {

        return By.xpath(doctorRowXPath(email)
                + "/td[" + column + "]");
    }

    public void waitForDoctor(String email) {

        wait.until(
                ExpectedConditions.refreshed(
                        ExpectedConditions.visibilityOfElementLocated(
                                doctorRowsByEmail(email))));
    }

    public int countDoctorsByEmail(String email) {

        waitForVisibility(doctorDirectory);

        return driver.findElements(
                doctorRowsByEmail(email)).size();
    }

    private String getDoctorCellText(String email, int column) {

        By cell = doctorCellByEmail(email, column);

        return wait.until(
                ExpectedConditions.refreshed(driver -> {

                    WebElement element = driver.findElement(cell);

                    if (!element.isDisplayed()) {
                        return null;
                    }

                    return element.getText();
                }));
    }

    public String getDoctorName(String email) {

        return getDoctorCellText(email, 2);
    }

    public String getDoctorSpecialization(String email) {

        return getDoctorCellText(email, 3);
    }

    public String getDoctorEmail(String email) {

        return getDoctorCellText(email, 4);
    }

    // ================= Validation Message =================

    public boolean isDuplicateEmailMessageDisplayed() {

        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            duplicateEmailMessage)).isDisplayed();

        } catch (TimeoutException e) {
            return false;
        }
    }
}
