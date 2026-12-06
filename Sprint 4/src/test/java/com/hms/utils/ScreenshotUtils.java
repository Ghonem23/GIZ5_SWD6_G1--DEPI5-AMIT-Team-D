
package com.hms.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Core framework component for ScreenshotUtils.
 */
public class ScreenshotUtils {

    public static String captureScreenshot(
            WebDriver driver, String testName) {

        try {
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern(
                            "yyyy-MM-dd_HH-mm-ss-SSS"));

            String safeTestName =
                    testName.replaceAll("[^a-zA-Z0-9_-]", "_");

            Path directory = Paths.get("target", "screenshots");

            Files.createDirectories(directory);

            Path screenshotPath = directory.resolve(
                    safeTestName + "_" + timestamp + "_"
                            + UUID.randomUUID() + ".png");

            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            Files.write(screenshotPath, screenshot);

            System.out.println("Screenshot saved: "
                    + screenshotPath.toAbsolutePath());

            return screenshotPath.toAbsolutePath().toString();

        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: "
                    + e.getMessage());

            return null;
        }
    }
}
