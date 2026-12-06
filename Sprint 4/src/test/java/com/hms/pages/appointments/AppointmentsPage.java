package com.hms.pages.appointments;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object encapsulating UI locators and user interactions for AppointmentsPage.
 */
public class AppointmentsPage extends BasePage {

    private static final String BOOK_FORM = "//form[.//button[contains(normalize-space(.),'Book')]]";

    private final By patientSelect = By.xpath("(" + BOOK_FORM + "//select)[1]");
    private final By doctorSelect = By.xpath("(" + BOOK_FORM + "//select)[2]");
    private final By dateTimeInput = By.xpath(BOOK_FORM + "//input[@type='datetime-local']");
    private final By reasonInput = By.xpath("(" + BOOK_FORM
            + "//input[not(@type='datetime-local')] | " + BOOK_FORM + "//textarea)[1]");
    private final By bookButton = By.xpath(BOOK_FORM + "//button[contains(normalize-space(.),'Book')]");

    private final By loadButton = By.xpath("//button[contains(normalize-space(.),'Load Appointments')]");
    private final By loadPatientSelect =
            By.xpath("(//button[contains(normalize-space(.),'Load Appointments')]/preceding::select)[last()]");

    public AppointmentsPage(WebDriver driver) {
        super(driver);
    }

    public void fillBookingForm(int patientIndex, int doctorIndex, String dateTimeLocal, String reason) {
        selectByIndex(patientSelect, patientIndex);
        selectByIndex(doctorSelect, doctorIndex);
        setValueViaJs(dateTimeInput, dateTimeLocal);
        type(reasonInput, reason);
    }

    public void clickBook() {
        safeClick(bookButton);
    }

    public void bookAppointment(int patientIndex, int doctorIndex, String dateTimeLocal, String reason) {
        fillBookingForm(patientIndex, doctorIndex, dateTimeLocal, reason);
        clickBook();
    }

    public void loadAppointments(int patientIndex) {
        selectByIndex(loadPatientSelect, patientIndex);
        safeClick(loadButton);
    }

    public boolean isReasonListed(String reason, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(
                    ExpectedConditions.presenceOfElementLocated(
                            By.xpath("//table//td[contains(normalize-space(.)," + xp(reason) + ")]")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isMessageDisplayed(String lowerCaseText, int seconds) {
        By message = By.xpath("//*[contains(translate(normalize-space(text()),"
                + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')," + xp(lowerCaseText) + ")]");
        return isVisibleWithin(message, seconds);
    }
}
