
package com.hms.listeners;

import com.hms.driver.DriverFactory;
import com.hms.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

/**
 * Core framework component for TestListener.
 */
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        Reporter.log(
                "STARTED: " + result.getName(), true
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        Reporter.log(
                "PASSED: " + result.getName(), true
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {

        Reporter.log(
                "FAILED: " + result.getName(), true
        );

        try {
            WebDriver driver = DriverFactory.getDriver();

            String screenshotPath =
                    ScreenshotUtils.captureScreenshot(
                            driver,
                            result.getName()
                    );

            if (screenshotPath != null) {

                String fileName = java.nio.file.Paths
                        .get(screenshotPath)
                        .getFileName()
                        .toString();

                Reporter.log(
                        "<a href='../screenshots/"
                                + fileName
                                + "' target='_blank'>"
                                + "View Failure Screenshot</a>",
                        true
                );

            } else {
                Reporter.log(
                        "Screenshot capture failed!", true
                );
            }

        } catch (Exception e) {

            Reporter.log(
                    "Screenshot unavailable: "
                            + e.getMessage(),
                    true
            );
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        Reporter.log(
                "SKIPPED: " + result.getName(), true
        );
    }
}
