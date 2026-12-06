
package com.hms.tests;

import com.hms.base.AdminBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated TestNG verification suite for AdminSessionTest.
 */
public class AdminSessionTest extends AdminBaseTest {

    @Test
    public void verifyAdminSessionIsReady() {

        Assert.assertEquals(
                dashboardPage.getDashboardHeading(),
                "Administrator Console"
        );

        Assert.assertTrue(
                dashboardPage.isLogoutButtonDisplayed(),
                "Admin session is not ready!"
        );

        System.out.println("Admin session is ready!");
    }
}
