package com.hms.pages.admissions;

import com.hms.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class AdmissionsPageBase extends BasePage {

    protected AdmissionsPageBase(WebDriver driver) {
        super(driver);
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean isPresentNow(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected boolean isVisibleWithin(By locator, int seconds) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(seconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void waitForToastToDisappear() {
        By anyToast = By.xpath("//*[contains(@class,'toast') or contains(@role,'alert')]");
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.invisibilityOfElementLocated(anyToast));
        } catch (TimeoutException ignored) {
        }
    }

    public boolean isToastShownWithin(int seconds) {
        By anyToast = By.xpath("//*[contains(@class,'toast') or contains(@role,'alert')]");
        return isVisibleWithin(anyToast, seconds);
    }
}