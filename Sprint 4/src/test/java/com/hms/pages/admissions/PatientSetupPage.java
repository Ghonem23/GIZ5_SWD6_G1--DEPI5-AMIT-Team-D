package com.hms.pages.admissions;

import com.hms.utils.admissions.AdmissionTestData.PatientData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Precondition helper for admission tests: registers a patient on the "Patients" tab.
 * (Open the tab first with dashboardPage.openPatients().)
 * Only what the Admissions scenarios need - the Patients module has its own pages.
 */
public class PatientSetupPage extends AdmissionsPageBase {

    private final By fullNameInput = By.xpath("//input[@placeholder='John Doe']");
    private final By emailInput = By.xpath("//input[@placeholder='john@example.com']");
    private final By phoneInput = By.xpath("//input[@placeholder='+91 98765 43210']");
    private final By dobInput = By.xpath("//label[contains(normalize-space(.),'Date of Birth')]//input");
    private final By createButton = By.xpath("//form//button[normalize-space()='Create Patient']");

    public PatientSetupPage(WebDriver driver) {
        super(driver);
    }

    public PatientSetupPage registerPatient(PatientData patient) {
        type(fullNameInput, patient.fullName());
        type(emailInput, patient.email());
        type(phoneInput, patient.phone());
        setValueViaJs(dobInput, patient.dateOfBirth());
        safeClick(createButton);
        return this;
    }

    /** Waits until the patient appears in the "Patient Records" table. */
    public PatientSetupPage waitUntilPatientListed(String fullName) {
        visible(By.xpath("//table//td[normalize-space()=" + xp(fullName) + "]"));
        return this;
    }
}
