
package com.hms.tests;

import com.hms.base.AdminBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.hms.config.ConfigReader;

import java.time.Duration;

/**
 * Automated TestNG verification suite for NavigationTest.
 */
public class NavigationTest extends AdminBaseTest {

    private void verifyActiveModule(String moduleName) {

        By activeButton = By.xpath(
                "//nav//button[contains(concat(' ', normalize-space(@class), ' '), ' active ')"
                        + " and normalize-space()='" + moduleName + "']"
        );

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigReader.getExplicitWait())
        );

        Assert.assertTrue(
                wait.until(ExpectedConditions
                                .visibilityOfElementLocated(activeButton))
                        .isDisplayed(),
                moduleName + " navigation failed!"
        );

        System.out.println(moduleName + " navigation successful!");
    }

    @Test
    public void verifyDoctorsNavigation() {
        dashboardPage.openDoctors();
        verifyActiveModule("Doctors");
    }

    @Test
    public void verifyPatientsNavigation() {
        dashboardPage.openPatients();
        verifyActiveModule("Patients");
    }

    @Test
    public void verifyAdmissionsNavigation() {
        dashboardPage.openAdmissions();
        verifyActiveModule("Admissions");
    }

    @Test
    public void verifyAppointmentsNavigation() {
        dashboardPage.openAppointments();
        verifyActiveModule("Appointments");
    }

    @Test
    public void verifyBillingNavigation() {
        dashboardPage.openBilling();
        verifyActiveModule("Billing");
    }

    @Test
    public void verifyOverviewNavigation() {
        dashboardPage.openPatients();
        verifyActiveModule("Patients");

        dashboardPage.openOverview();
        verifyActiveModule("Overview");
    }
}
