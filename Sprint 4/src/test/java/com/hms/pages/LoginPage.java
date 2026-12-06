
package com.hms.pages;

import com.hms.base.BasePage;
import com.hms.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object encapsulating UI locators and user interactions for LoginPage.
 */
public class LoginPage extends BasePage {

    private final By usernameField =
            By.cssSelector("input[placeholder='Enter your username']");

    private final By passwordField =
            By.cssSelector("input[type='password']");

    private final By signInButton =
            By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        driver.get(ConfigReader.getBaseUrl());
    }

    public void enterUsername(String username) {
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickSignIn() {
        click(signInButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickSignIn();
    }
}
