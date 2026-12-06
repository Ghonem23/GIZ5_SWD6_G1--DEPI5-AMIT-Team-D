package com.hms.pages.admissions;

import com.hms.utils.admissions.AdmissionTestData.AdmissionData;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * "Admissions" tab: Admit Patient form (left) and admissions list with Discharge (right).
 * Open the tab first with dashboardPage.openAdmissions().
 */
public class AdmissionsPage extends AdmissionsPageBase {

    /** One row of the admissions table: ID | Ward | Admitted | Status | Actions. */
    public record AdmissionRow(String id, String ward, String status, boolean canDischarge) {
    }

    // ----- Admit Patient form -----
    private final By formPatientSelect = By.xpath("//form//label[normalize-space(text())='Patient']//select");
    private final By wardInput = By.xpath("//form//input[@placeholder='General / ICU']");
    private final By reasonInput = By.xpath("//form//input[@placeholder='Observation']");
    private final By admitDateInput = By.xpath("//form//label[contains(normalize-space(.),'Admit Date/Time')]//input");
    private final By admitButton = By.xpath("//form//button[normalize-space()='Admit Patient']");

    // ----- Admissions list panel (the <article> that contains the "Load Admissions" button) -----
    private static final String LIST_PANEL = "//article[.//button[normalize-space()='Load Admissions']]";
    private final By listPatientSelect = By.xpath(LIST_PANEL + "//select");
    private final By loadButton = By.xpath(LIST_PANEL + "//button[normalize-space()='Load Admissions']");
    private final By dataRows = By.xpath(LIST_PANEL + "//tbody/tr[not(td[@colspan])]");
    private final By dischargeButton = By.xpath(LIST_PANEL
            + "//tbody/tr[.//span[contains(@class,'badge')][normalize-space()='ADMITTED']]//button[normalize-space()='Discharge']");

    // ----- Login screen (used to confirm a logout) -----
    private final By loginHeading = By.xpath("//h1[normalize-space()='Welcome Back']");

    public AdmissionsPage(WebDriver driver) {
        super(driver);
    }

    // ---------- admit ----------

    public AdmissionsPage fillAdmissionForm(String patientName, AdmissionData data) {
        // The app refreshes the right-hand list for the patient selected there after every admission,
        // so keep that selection in sync with the patient being admitted.
        selectByVisibleText(listPatientSelect, patientName);
        selectByVisibleText(formPatientSelect, patientName);
        type(wardInput, data.ward());
        type(reasonInput, data.reason());
        setValueViaJs(admitDateInput, data.admitDateTime());
        return this;
    }

    /**
     * Empties every field of the admit form. The app only resets the form after a SUCCESSFUL admission,
     * so after a rejected attempt the old values are still there.
     */
    public AdmissionsPage clearAdmissionForm() {
        selectByVisibleText(formPatientSelect, "Select patient");
        setValueViaJs(wardInput, "");
        setValueViaJs(reasonInput, "");
        setValueViaJs(admitDateInput, "");
        return this;
    }

    public AdmissionsPage submitAdmission() {
        safeClick(admitButton);
        return this;
    }

    public AdmissionsPage admitPatient(String patientName, AdmissionData data) {
        return fillAdmissionForm(patientName, data).submitAdmission();
    }

    /** Result of the browser's built-in HTML5 validation (required fields) for the admit form. */
    public boolean isAdmissionFormValid() {
        WebElement button = visible(admitButton);
        return Boolean.TRUE.equals(((JavascriptExecutor) driver)
                .executeScript("return arguments[0].form.checkValidity();", button));
    }

    public String getWardFieldValue() {
        return visible(wardInput).getDomProperty("value");
    }

    // ---------- list / discharge ----------

    public AdmissionsPage loadAdmissionsFor(String patientName) {
        selectByVisibleText(listPatientSelect, patientName);
        safeClick(loadButton);
        return this;
    }

    public AdmissionsPage waitForRowCount(int expected) {
        wait.until(d -> d.findElements(dataRows).size() == expected);
        return this;
    }

    public List<AdmissionRow> getRows() {
        List<AdmissionRow> rows = new ArrayList<>();
        for (WebElement tr : driver.findElements(dataRows)) {
            List<WebElement> cells = tr.findElements(By.tagName("td"));
            if (cells.size() < 5) {
                continue;
            }
            rows.add(new AdmissionRow(
                    cells.get(0).getDomProperty("textContent").trim(),
                    cells.get(1).getDomProperty("textContent").trim(),
                    cells.get(3).getDomProperty("textContent").trim(),
                    !cells.get(4).findElements(By.tagName("button")).isEmpty()));
        }
        return rows;
    }

    public AdmissionsPage dischargeActiveAdmission() {
        safeClick(dischargeButton);
        return this;
    }

    /** Waits until a row with this ward and status is shown (status is ADMITTED or DISCHARGED). */
    public AdmissionsPage waitForRow(String ward, String status) {
        visible(By.xpath(LIST_PANEL + "//tbody/tr[td[2][normalize-space()=" + xp(ward) + "]]"
                + "[td[4]//span[normalize-space()='" + status + "']]"));
        return this;
    }

    public boolean isDischargeButtonPresent() {
        return isPresentNow(dischargeButton);
    }

    // ---------- after logout ----------

    public boolean isLoginScreenDisplayed() {
        return isVisibleWithin(loginHeading, 10);
    }
}
