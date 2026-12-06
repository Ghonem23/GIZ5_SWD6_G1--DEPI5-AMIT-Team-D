package com.hms.tests.patients;

import com.hms.base.AdminBaseTest;
import com.hms.pages.patients.PatientsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PatientsTest extends AdminBaseTest {

    private PatientsPage patientsPage;

    // بيشتغل قبل كل اختبار (بعد تسجيل الدخول)
    @BeforeMethod
    public void goToPatientsTab() {
        dashboardPage.openPatients();
        patientsPage = new PatientsPage(driver);
    }

    // إيميل جديد كل مرة عشان ما يتكررش
    private String newEmail() {
        return "test" + System.currentTimeMillis() + "@example.com";
    }

    // ========== 1) Positive: بيانات صحيحة ==========
    @Test
    public void createPatientWithValidData() {
        String email = newEmail();

        patientsPage.enterName("Omar Ali");
        patientsPage.enterEmail(email);
        patientsPage.enterPhone("01012345678");
        patientsPage.enterDob("08201990");
        patientsPage.clickCreate();

        Assert.assertTrue(
                patientsPage.isPatientInTable("Omar Ali", email, "01012345678"),
                "Patient should appear in the table");
    }

    // ========== 2) Negative: الاسم فاضي ==========
    @Test
    public void emptyNameShouldNotCreatePatient() {
        int rowsBefore = patientsPage.getRowCount();

        // مش بنكتب الاسم (سايبينه فاضي)
        patientsPage.enterEmail(newEmail());
        patientsPage.enterPhone("01012345678");
        patientsPage.enterDob("08201990");
        patientsPage.clickCreate();

        int rowsAfter = patientsPage.getRowCount();
        Assert.assertEquals(rowsAfter, rowsBefore, "No patient should be added");
    }

    // ========== 3) Edge: تليفون 15 رقم (الحد الأقصى) ==========
    @Test
    public void phoneWith15DigitsShouldBeAccepted() {
        String email = newEmail();
        String phone15 = "012543286543223";

        patientsPage.enterName("Omar Ali");
        patientsPage.enterEmail(email);
        patientsPage.enterPhone(phone15);
        patientsPage.enterDob("08201990");
        patientsPage.clickCreate();

        Assert.assertTrue(
                patientsPage.isPatientInTable("Omar Ali", email, phone15),
                "Patient with 15-digit phone should be created");
    }
}