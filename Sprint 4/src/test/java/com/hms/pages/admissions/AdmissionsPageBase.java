package com.hms.pages.admissions;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base page object providing shared visibility and transient toast helpers for Admissions pages.
 */
public abstract class AdmissionsPageBase extends BasePage {

    private static final By TOAST_LOCATOR = By.xpath(
            "//*[contains(@class,'toast') or contains(@role,'alert') or contains(@class,'notification') or contains(@class,'alert')]"
    );

    protected AdmissionsPageBase(WebDriver driver) {
        super(driver);
    }

    /** Waits until the target element is visible in the DOM. */
    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Checks immediately whether at least one matching element exists in the DOM. */
    protected boolean isPresentNow(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    /** Polls up to the specified timeout for an element to become visible. */
    protected boolean isVisibleWithin(By locator, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Waits for any active notification toast to disappear before triggering new actions. */
    public void waitForToastToDisappear() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(8))
                    .until(ExpectedConditions.invisibilityOfElementLocated(TOAST_LOCATOR));
        } catch (TimeoutException ignored) {
        }
    }

    /** Returns true if a notification toast becomes visible within the given duration. */
    public boolean isToastShownWithin(int seconds) {
        return isVisibleWithin(TOAST_LOCATOR, seconds);
    }
}
