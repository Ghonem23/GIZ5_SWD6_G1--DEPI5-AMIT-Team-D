
package com.hms.pages;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    // Dashboard Locators
    private final By dashboardHeading =
            By.xpath("//h1[normalize-space()='Administrator Console']");

    private final By username =
            By.className("user-name");

    private final By userRole =
            By.className("user-role");

    private final By logoutButton =
            By.xpath("//button[span[normalize-space()='Logout']]");

    // Navigation Locators
    private final By overviewButton =
            By.xpath("//nav//button[normalize-space()='Overview']");

    private final By doctorsButton =
            By.xpath("//nav//button[normalize-space()='Doctors']");

    private final By patientsButton =
            By.xpath("//nav//button[normalize-space()='Patients']");

    private final By admissionsButton =
            By.xpath("//nav//button[normalize-space()='Admissions']");

    private final By appointmentsButton =
            By.xpath("//nav//button[normalize-space()='Appointments']");

    private final By billingButton =
            By.xpath("//nav//button[normalize-space()='Billing']");

    // Constructor
    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // Dashboard Information
    public String getDashboardHeading() {
        return getText(dashboardHeading);
    }

    public String getUsername() {
        return getText(username);
    }

    public String getUserRole() {
        return getText(userRole);
    }

    public boolean isLogoutButtonDisplayed() {
        return isDisplayed(logoutButton);
    }

    // Navigation Actions
    public void openOverview() {
        click(overviewButton);
    }

    public void openDoctors() {
        click(doctorsButton);
    }

    public void openPatients() {
        click(patientsButton);
    }

    public void openAdmissions() {
        click(admissionsButton);
    }

    public void openAppointments() {
        click(appointmentsButton);
    }

    public void openBilling() {
        click(billingButton);
    }

    // Logout Action
    public void logout() {
        click(logoutButton);
    }
}
