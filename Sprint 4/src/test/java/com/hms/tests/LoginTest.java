
package com.hms.tests;

import com.hms.base.BaseTest;
import com.hms.pages.LoginPage;
import com.hms.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated TestNG verification suite for LoginTest.
 */
public class LoginTest extends BaseTest {

    @Test
    public void verifySuccessfulAdminLogin() {

        String username = System.getenv("HMS_USERNAME");
        String password = System.getenv("HMS_PASSWORD");

        Assert.assertNotNull(username, "Username is not configured!");
        Assert.assertNotNull(password, "Password is not configured!");

        LoginPage loginPage = new LoginPage(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);

        loginPage.openPage();
        loginPage.login(username, password);

        Assert.assertEquals(
                dashboardPage.getDashboardHeading(),
                "Administrator Console",
                "Incorrect dashboard heading!"
        );

        Assert.assertEquals(
                dashboardPage.getUsername(),
                username,
                "Incorrect username!"
        );

        Assert.assertTrue(
                "Administrator".equalsIgnoreCase(
                        dashboardPage.getUserRole()
                ),
                "Incorrect user role!"
        );

        Assert.assertTrue(
                dashboardPage.isLogoutButtonDisplayed(),
                "Logout button is not displayed!"
        );
    }
}
