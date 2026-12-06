package com.hms.tests.doctors;

import com.hms.base.AdminBaseTest;
import com.hms.pages.doctors.DoctorsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.UUID;

public class DoctorsTest extends AdminBaseTest {

    private DoctorsPage doctorsPage;

    @BeforeMethod
    public void openDoctorsModule() {

        dashboardPage.openDoctors();
        doctorsPage = new DoctorsPage(driver);
    }

    // ================= Happy Scenario =================
    // TC-01 & TC-03

    @Test(description = "TC-01, TC-03: Add doctor and verify persistence")
    public void addDoctorWithValidDataAndVerifyPersistence() {

        String name = "Dr. Automation Happy";
        String specialization = "Cardiology";
        String email = uniqueEmail();

        doctorsPage.addDoctor(name, specialization, email);

        doctorsPage.waitForDoctor(email);

        verifyDoctorDetails(name, specialization, email);

        Assert.assertEquals(
                doctorsPage.countDoctorsByEmail(email),
                1,
                "Exactly one doctor should be created"
        );

        refreshDoctorsModule();

        doctorsPage.waitForDoctor(email);

        verifyDoctorDetails(name, specialization, email);

        Assert.assertEquals(
                doctorsPage.countDoctorsByEmail(email),
                1,
                "Doctor should persist after refresh"
        );
    }

    // ================= Negative Scenario =================
    // TC-09

    @Test(description = "TC-09: Reject duplicate doctor email")
    public void duplicateDoctorEmailIsRejected() {

        String email = uniqueEmail();

        // Create the first doctor
        doctorsPage.addDoctor(
                "Dr. Original",
                "Cardiology",
                email
        );

        doctorsPage.waitForDoctor(email);

        Assert.assertEquals(
                doctorsPage.countDoctorsByEmail(email),
                1,
                "Precondition: first doctor must exist"
        );

        // Attempt to create a duplicate doctor
        doctorsPage.addDoctor(
                "Dr. Duplicate",
                "Neurology",
                email
        );

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(
                doctorsPage.isDuplicateEmailMessageDisplayed(),
                "Expected message: Doctor email already exists"
        );

        refreshDoctorsModule();

        doctorsPage.waitForDoctor(email);

        softAssert.assertEquals(
                doctorsPage.countDoctorsByEmail(email),
                1,
                "Duplicate email must not create another record"
        );

        softAssert.assertEquals(
                doctorsPage.getDoctorName(email),
                "Dr. Original",
                "Original doctor name must remain unchanged"
        );

        softAssert.assertEquals(
                doctorsPage.getDoctorSpecialization(email),
                "Cardiology",
                "Original specialization must remain unchanged"
        );

        softAssert.assertAll();
    }

    // ================= Edge Scenario =================
    // TC-14

    @Test(description = "TC-14: Double-click Create Doctor creates one record")
    public void doubleClickSaveCreatesOnlyOneDoctor() {

        String name = "Dr. Automation Edge";
        String specialization = "Dermatology";
        String email = uniqueEmail();

        doctorsPage.fillDoctorForm(
                name,
                specialization,
                email
        );

        doctorsPage.doubleClickCreateDoctor();

        doctorsPage.waitForDoctor(email);

        Assert.assertEquals(
                doctorsPage.countDoctorsByEmail(email),
                1,
                "Double-click must create exactly one doctor"
        );

        refreshDoctorsModule();

        doctorsPage.waitForDoctor(email);

        Assert.assertEquals(
                doctorsPage.countDoctorsByEmail(email),
                1,
                "Only one doctor should persist after double-click"
        );

        verifyDoctorDetails(name, specialization, email);
    }

    // ================= Helper Methods =================

    private String uniqueEmail() {

        return "doctor." + UUID.randomUUID() + "@example.com";
    }

    private void refreshDoctorsModule() {

        driver.navigate().refresh();
        dashboardPage.openDoctors();
    }

    private void verifyDoctorDetails(
            String name,
            String specialization,
            String email) {

        Assert.assertEquals(
                doctorsPage.getDoctorName(email),
                name,
                "Doctor name does not match"
        );

        Assert.assertEquals(
                doctorsPage.getDoctorSpecialization(email),
                specialization,
                "Doctor specialization does not match"
        );

        Assert.assertEquals(
                doctorsPage.getDoctorEmail(email),
                email,
                "Doctor email does not match"
        );
    }
}
