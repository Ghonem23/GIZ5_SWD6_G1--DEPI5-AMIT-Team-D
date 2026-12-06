package com.hms.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.hms.stepdefinitions", "com.hms.hooks"},
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",
                "json:target/cucumber-report.json"
        },
        monochrome = true
)
/**
 * Core framework component for TestRunner.
 */
public class TestRunner extends AbstractTestNGCucumberTests {
}
