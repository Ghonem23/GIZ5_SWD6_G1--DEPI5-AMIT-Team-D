package com.hms.tests.admissions;

import com.hms.pages.admissions.AdmissionsPage;
import com.hms.pages.admissions.AdmissionsPage.AdmissionRow;
import com.hms.pages.admissions.PatientSetupPage;
import com.hms.utils.admissions.AdmissionTestData;
import com.hms.utils.admissions.AdmissionTestData.AdmissionData;
import com.hms.utils.admissions.AdmissionTestData.PatientData;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

/**
 * POSITIVE E2E - happy path of the admission module (Admin role).
 * Register a patient, admit, see the admission in the list, discharge, log out.
 */
public class PositiveAdmissionE2ETest extends AdmissionsBaseTest {

    @Test(description = "POS-E2E-01: Admin registers, admits and discharges a patient")
    public void adminAdmitsAndDischargesPatient() {
        PatientData patient = AdmissionTestData.newPatient("Positive");
        AdmissionData admission = AdmissionTestData.newAdmission("ICU", "Post-surgery observation");

        step("1. Admin session is ready (login done by AdminBaseTest)");
        Assert.assertEquals(dashboardPage.getDashboardHeading(), "Administrator Console", "Dashboard heading");

        step("2. Register a new patient (precondition for admission)");
        dashboardPage.openPatients();
        PatientSetupPage patientSetup = new PatientSetupPage(driver);
        patientSetup.registerPatient(patient);
        patientSetup.waitForToast("Patient created successfully");
        patientSetup.waitUntilPatientListed(patient.fullName());

        step("3. Admit the patient to the ICU");
        dashboardPage.openAdmissions();
        AdmissionsPage admissionsPage = new AdmissionsPage(driver);
        admissionsPage.admitPatient(patient.fullName(), admission);
        admissionsPage.waitForToast("Patient admitted successfully");
        Assert.assertEquals(admissionsPage.getWardFieldValue(), "", "Admit form should be cleared after success");

        step("4. Load the patient's admissions and verify the new admission is ADMITTED");
        admissionsPage.loadAdmissionsFor(patient.fullName()).waitForRowCount(1);
        List<AdmissionRow> rows = admissionsPage.getRows();
        Assert.assertEquals(rows.size(), 1, "Exactly one admission expected");
        Assert.assertEquals(rows.get(0).ward(), "ICU", "Ward");
        Assert.assertEquals(rows.get(0).status(), "ADMITTED", "Status after admission");
        Assert.assertTrue(rows.get(0).canDischarge(), "Discharge button should be available");

        step("5. Discharge the patient");
        admissionsPage.dischargeActiveAdmission();
        admissionsPage.waitForToast("Action successful");
        admissionsPage.waitForRow("ICU", "DISCHARGED");
        Assert.assertFalse(admissionsPage.isDischargeButtonPresent(), "No Discharge button after discharge");

        step("6. Log out");
        dashboardPage.logout();
        Assert.assertTrue(admissionsPage.isLoginScreenDisplayed(), "Login page should be shown after logout");
    }
}
