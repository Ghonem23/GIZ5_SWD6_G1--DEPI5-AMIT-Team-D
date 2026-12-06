package com.hms.tests.admissions;

import com.hms.pages.admissions.AdmissionsPage;
import com.hms.pages.admissions.PatientSetupPage;
import com.hms.utils.admissions.AdmissionTestData;
import com.hms.utils.admissions.AdmissionTestData.AdmissionData;
import com.hms.utils.admissions.AdmissionTestData.PatientData;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * NEGATIVE E2E (Admin role) - invalid admission attempts must be rejected:
 *  - admitting a patient who is already admitted,
 *  - submitting the admit form with the required fields empty,
 * and neither attempt may create an extra admission.
 */
public class NegativeAdmissionE2ETest extends AdmissionsBaseTest {

    @Test(description = "NEG-E2E-01: Duplicate admission and empty admit form are rejected")
    public void invalidAdmissionAttemptsAreRejected() {
        PatientData patient = AdmissionTestData.newPatient("Negative");
        AdmissionData admission = AdmissionTestData.newAdmission("General", "Observation");

        step("1. Admin session is ready (login done by AdminBaseTest)");
        Assert.assertEquals(dashboardPage.getDashboardHeading(), "Administrator Console", "Dashboard heading");

        step("2. Register a patient");
        dashboardPage.openPatients();
        PatientSetupPage patientSetup = new PatientSetupPage(driver);
        patientSetup.registerPatient(patient);
        patientSetup.waitForToast("Patient created successfully");
        patientSetup.waitUntilPatientListed(patient.fullName());

        step("3. Admit the patient once (this one is valid)");
        dashboardPage.openAdmissions();
        AdmissionsPage admissionsPage = new AdmissionsPage(driver);
        admissionsPage.admitPatient(patient.fullName(), admission);
        admissionsPage.waitForToast("Patient admitted successfully");

        step("4. Admit the SAME patient again -> must be rejected");
        admissionsPage.admitPatient(patient.fullName(), admission);
        String errorToast = admissionsPage.waitForToast("Patient already admitted");
        Assert.assertTrue(errorToast.contains("Patient already admitted"), "Duplicate admission message: " + errorToast);

        step("5. Submit the admit form with all fields empty -> blocked by validation");
        admissionsPage.clearAdmissionForm();          // the app keeps old values after a rejected attempt
        admissionsPage.waitForToastToDisappear();     // so the previous toast cannot be mistaken for a new one
        Assert.assertFalse(admissionsPage.isAdmissionFormValid(),
                "Empty admit form must be invalid (required fields)");
        admissionsPage.submitAdmission();
        Assert.assertFalse(admissionsPage.isToastShownWithin(2),
                "No success/error toast expected when the browser blocks the submit");

        step("6. Verify only ONE admission exists for the patient");
        admissionsPage.loadAdmissionsFor(patient.fullName()).waitForRowCount(1);
        Assert.assertEquals(admissionsPage.getRows().size(), 1, "Rejected attempts must not create admissions");
    }
}
