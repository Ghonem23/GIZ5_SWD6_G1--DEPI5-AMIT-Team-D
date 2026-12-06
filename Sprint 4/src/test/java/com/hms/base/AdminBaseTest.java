
package com.hms.base;

import com.hms.pages.LoginPage;
import com.hms.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;

/**
 * Automated TestNG verification suite for AdminBaseTest.
 */
public abstract class AdminBaseTest extends BaseTest {

    protected DashboardPage dashboardPage;

    @BeforeMethod
    public void loginAsAdmin() {

        String username = System.getenv("HMS_USERNAME");
        String password = System.getenv("HMS_PASSWORD");

        Assert.assertNotNull(
                username,
                "HMS_USERNAME is not configured!"
        );

        Assert.assertNotNull(
                password,
                "HMS_PASSWORD is not configured!"
        );

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openPage();
        loginPage.login(username, password);

        dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(
                "Administrator".equalsIgnoreCase(
                        dashboardPage.getUserRole()
                ),
                "Admin login failed!"
        );
    }
}
