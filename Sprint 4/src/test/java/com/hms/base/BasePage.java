package com.hms.base;

import com.hms.config.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object encapsulating UI locators and user interactions for BasePage.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final By toastLocator = By.cssSelector(".toast");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));
    }

    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void safeClick(By locator) {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                click(locator);
                return;
            } catch (ElementClickInterceptedException | StaleElementReferenceException e) {
                if (attempt == 2) {
                    WebElement el = driver.findElement(locator);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
                }
            }
        }
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    /** Sets React-controlled inputs (date, datetime-local, or stubborn fields) natively. */
    protected void setValueViaJs(By locator, String value) {
        WebElement element = waitForVisibility(locator);
        ((JavascriptExecutor) driver).executeScript(
                "const el = arguments[0];"
                        + "const setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;"
                        + "setter.call(el, arguments[1]);"
                        + "el.dispatchEvent(new Event('input', { bubbles: true }));"
                        + "el.dispatchEvent(new Event('change', { bubbles: true }));",
                element, value);
    }

    protected void selectByVisibleText(By selectLocator, String optionText) {
        wait.until(d -> {
            try {
                return new Select(d.findElement(selectLocator)).getOptions().stream()
                        .anyMatch(o -> o.getText().trim().equals(optionText));
            } catch (StaleElementReferenceException | NoSuchElementException e) {
                return false;
            }
        });
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                new Select(driver.findElement(selectLocator)).selectByVisibleText(optionText);
                return;
            } catch (StaleElementReferenceException e) {
                if (attempt == 2) throw e;
            }
        }
    }

    protected void selectByIndex(By selectLocator, int index) {
        waitForVisibility(selectLocator);
        wait.until(d -> new Select(d.findElement(selectLocator)).getOptions().size() > index);
        new Select(driver.findElement(selectLocator)).selectByIndex(index);
    }

    protected String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisibility(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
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

    protected boolean isPresentNow(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected static String xp(String value) {
        if (!value.contains("'")) return "'" + value + "'";
        if (!value.contains("\"")) return "\"" + value + "\"";
        String[] parts = value.split("'", -1);
        StringBuilder sb = new StringBuilder("concat(");
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) sb.append(", \"'\", ");
            sb.append("'").append(parts[i]).append("'");
        }
        return sb.append(")").toString();
    }

    public String waitForToast(String expectedText) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(toastLocator, expectedText));
        return driver.findElement(toastLocator).getText().trim();
    }

    public void waitForToastToDisappear() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));
    }

    public boolean isToastShownWithin(int seconds) {
        return isVisibleWithin(toastLocator, seconds);
    }
}
