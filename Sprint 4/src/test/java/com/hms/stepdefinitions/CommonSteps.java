package com.hms.stepdefinitions;

import com.hms.config.ConfigReader;
import com.hms.driver.DriverFactory;
import com.hms.pages.DashboardPage;
import com.hms.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

/**
 * Cucumber step definitions mapping Gherkin scenarios for CommonSteps.
 */
public class CommonSteps {

    private final TestContext context;

    public CommonSteps(TestContext context) {
        this.context = context;
    }

    @Given("the user opens the HMS application")
    public void theUserOpensTheHmsApplication() {
        DriverFactory.getDriver().get(ConfigReader.getBaseUrl());
    }

    @Then("the page title should be {string}")
    public void thePageTitleShouldBe(String expectedTitle) {
        Assert.assertEquals(DriverFactory.getDriver().getTitle(), expectedTitle, "Unexpected HMS page title!");
    }

    @When("the user logs in with valid administrator credentials")
    public void theUserLogsInWithValidAdministratorCredentials() {
        WebDriver driver = DriverFactory.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openPage();
        loginPage.login(ConfigReader.getAdminUsername(), ConfigReader.getAdminPassword());
        context.dashboardPage = new DashboardPage(driver);
    }

    @Then("the Administrator Console dashboard should be displayed")
    public void theAdministratorConsoleDashboardShouldBeDisplayed() {
        Assert.assertEquals(context.dashboardPage.getDashboardHeading(), "Administrator Console");
        Assert.assertTrue("Administrator".equalsIgnoreCase(context.dashboardPage.getUserRole()));
        Assert.assertTrue(context.dashboardPage.isLogoutButtonDisplayed());
    }

    @Given("the administrator is logged in on the dashboard")
    public void theAdministratorIsLoggedInOnTheDashboard() {
        theUserLogsInWithValidAdministratorCredentials();
        Assert.assertEquals(context.dashboardPage.getDashboardHeading(), "Administrator Console");
    }

    @When("the administrator navigates to the {string} module")
    public void theAdministratorNavigatesToTheModule(String module) {
        switch (module) {
            case "Doctors" -> context.dashboardPage.openDoctors();
            case "Patients" -> context.dashboardPage.openPatients();
            case "Admissions" -> context.dashboardPage.openAdmissions();
            case "Appointments" -> context.dashboardPage.openAppointments();
            case "Billing" -> context.dashboardPage.openBilling();
            case "Overview" -> {
                context.dashboardPage.openPatients();
                context.dashboardPage.openOverview();
            }
            default -> throw new IllegalArgumentException("Unknown module: " + module);
        }
    }

    @Then("the {string} navigation tab should be active")
    public void theNavigationTabShouldBeActive(String moduleName) {
        By activeButton = By.xpath(
                "//nav//button[contains(concat(' ', normalize-space(@class), ' '), ' active ')"
                        + " and normalize-space()='" + moduleName + "']");
        WebDriverWait wait = new WebDriverWait(
                DriverFactory.getDriver(), Duration.ofSeconds(ConfigReader.getExplicitWait()));
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(activeButton)).isDisplayed(),
                moduleName + " navigation failed!");
    }

    @When("the administrator logs out")
    public void theAdministratorLogsOut() {
        context.dashboardPage.logout();
    }
}
