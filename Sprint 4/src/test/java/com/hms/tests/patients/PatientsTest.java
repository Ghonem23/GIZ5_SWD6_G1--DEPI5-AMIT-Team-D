package com.hms.tests.patients;

import com.hms.base.AdminBaseTest;
import com.hms.pages.patients.PatientsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Automated TestNG verification suite for PatientsTest.
 */
public class PatientsTest extends AdminBaseTest {

    private PatientsPage patientsPage;

    @BeforeMethod
    public void goToPatientsTab() {
        dashboardPage.openPatients();
        patientsPage = new PatientsPage(driver);
    }

    private String newEmail() {
        return "test" + System.currentTimeMillis() + "@example.com";
    }

    @Test
    public void createPatientWithValidData() {
        String email = newEmail();

        patientsPage.enterName("John Doe");
        patientsPage.enterEmail(email);
        patientsPage.enterPhone("01151476406");
        patientsPage.enterDob("08201990");
        patientsPage.clickCreate();

        Assert.assertTrue(
                patientsPage.isPatientInTable("John Doe", email, "01151476406"),
                "Patient should appear in the table");
    }

    @Test
    public void emptyNameShouldNotCreatePatient() {
        int rowsBefore = patientsPage.getRowCount();

        patientsPage.enterEmail(newEmail());
        patientsPage.enterPhone("01151476406");
        patientsPage.enterDob("08201990");
        patientsPage.clickCreate();

        int rowsAfter = patientsPage.getRowCount();
        Assert.assertEquals(rowsAfter, rowsBefore, "No patient should be added");
    }

    @Test
    public void phoneWith15DigitsShouldBeAccepted() {
        String email = newEmail();
        String phone15 = "012543286543223";

        patientsPage.enterName("John Doe");
        patientsPage.enterEmail(email);
        patientsPage.enterPhone(phone15);
        patientsPage.enterDob("08201990");
        patientsPage.clickCreate();

        Assert.assertTrue(
                patientsPage.isPatientInTable("John Doe", email, phone15),
                "Patient with 15-digit phone should be created");
    }
}
