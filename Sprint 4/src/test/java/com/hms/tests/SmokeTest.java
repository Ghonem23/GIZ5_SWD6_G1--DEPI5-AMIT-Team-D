
package com.hms.tests;

import com.hms.base.BaseTest;
import com.hms.config.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automated TestNG verification suite for SmokeTest.
 */
public class SmokeTest extends BaseTest {

    @Test
    public void verifyHMSApplicationOpens() {

        String baseUrl = ConfigReader.getBaseUrl();

        driver.get(baseUrl);

        String pageTitle = driver.getTitle();
        String currentUrl = driver.getCurrentUrl();

        System.out.println("Page Title: " + pageTitle);
        System.out.println("Current URL: " + currentUrl);

        Assert.assertNotNull(
                currentUrl,
                "Current URL is null!"
        );

        Assert.assertTrue(
                currentUrl.startsWith(baseUrl),
                "HMS application did not open successfully!"
        );

        Assert.assertEquals(
                pageTitle,
                "HMS Control Center",
                "Unexpected HMS page title!"
        );
    }
}
