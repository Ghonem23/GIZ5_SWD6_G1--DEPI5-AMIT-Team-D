package com.hms.tests.admissions;

import com.hms.pages.admissions.AdmissionsPage;
import com.hms.pages.admissions.AdmissionsPage.AdmissionRow;
import com.hms.pages.admissions.PatientSetupPage;
import com.hms.utils.admissions.AdmissionTestData;
import com.hms.utils.admissions.AdmissionTestData.PatientData;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * EDGE CASE E2E (Admin role):
 *  - patient name with accents / apostrophe / hyphen,
 *  - whitespace-only ward (passes the browser's "required" check, must be rejected by the server),
 *  - ward at the 255-character boundary (accepted),
 *  - re-admission of the same patient after discharge, with a 1-character ward (accepted).
 */
public class EdgeCaseAdmissionE2ETest extends AdmissionsBaseTest {

    private static final int WARD_MAX_LENGTH = 255; // default length of a JPA String column

    @Test(description = "EDGE-E2E-01: Special characters, whitespace ward, 255-char ward, re-admission after discharge")
    public void boundaryValuesAndReadmissionAfterDischarge() {
        PatientData patient = AdmissionTestData.newPatientWithSpecialCharacters();
        String longWard = "W".repeat(WARD_MAX_LENGTH);

        step("1. Admin session is ready (login done by AdminBaseTest)");
        Assert.assertEquals(dashboardPage.getDashboardHeading(), "Administrator Console", "Dashboard heading");

        step("2. Register a patient whose name contains an accent, an apostrophe and a hyphen");
        dashboardPage.openPatients();
        PatientSetupPage patientSetup = new PatientSetupPage(driver);
        patientSetup.registerPatient(patient);
        patientSetup.waitForToast("Patient created successfully");
        patientSetup.waitUntilPatientListed(patient.fullName());

        step("3. Whitespace-only ward -> accepted by the browser, rejected by the server");
        dashboardPage.openAdmissions();
        AdmissionsPage admissionsPage = new AdmissionsPage(driver);
        admissionsPage.admitPatient(patient.fullName(), AdmissionTestData.newAdmission("   ", "Edge case"));
        String validationToast = admissionsPage.waitForToast("must not be blank");
        Assert.assertTrue(validationToast.contains("ward"), "Message should name the ward field: " + validationToast);

        step("4. Ward with exactly 255 characters (upper boundary) -> accepted");
        admissionsPage.admitPatient(patient.fullName(), AdmissionTestData.newAdmission(longWard, "Boundary test"));
        admissionsPage.waitForToast("Patient admitted successfully");
        admissionsPage.loadAdmissionsFor(patient.fullName()).waitForRowCount(1);
        AdmissionRow first = admissionsPage.getRows().get(0);
        Assert.assertEquals(first.ward(), longWard, "Full 255-character ward must be stored and shown");
        Assert.assertEquals(first.status(), "ADMITTED", "Status after admission");

        step("5. Discharge the patient");
        admissionsPage.dischargeActiveAdmission();
        admissionsPage.waitForToast("Action successful");
        admissionsPage.waitForRow(longWard, "DISCHARGED");

        step("6. Re-admit the SAME patient after discharge with a 1-character ward (lower boundary) -> accepted");
        admissionsPage.admitPatient(patient.fullName(), AdmissionTestData.newAdmission("A", "Re-admission"));
        admissionsPage.waitForToast("Patient admitted successfully");

        step("7. History shows both admissions: one DISCHARGED and one ADMITTED");
        admissionsPage.loadAdmissionsFor(patient.fullName()).waitForRowCount(2);
        List<AdmissionRow> rows = admissionsPage.getRows();
        Set<String> statuses = rows.stream().map(AdmissionRow::status).collect(Collectors.toSet());
        Assert.assertEquals(rows.size(), 2, "Two admissions expected in the history");
        Assert.assertEquals(statuses, Set.of("ADMITTED", "DISCHARGED"), "Statuses in history");
        Assert.assertTrue(rows.stream().anyMatch(r -> r.ward().equals("A") && r.status().equals("ADMITTED")),
                "The re-admission to ward 'A' must be ADMITTED");
    }
}
