package com.osmosai.ui.hooks;

import com.osmosai.ui.driver.DriverManager;
import com.thoughtworks.gauge.AfterScenario;
import com.thoughtworks.gauge.ExecutionContext;
import com.thoughtworks.gauge.Gauge;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Runs after each UI scenario — captures screenshot on failure and quits the browser.
 */
public class UIAfterScenarioHook {

    @AfterScenario(tags = {"ui"})
    public void tearDownBrowser(ExecutionContext context) {
        try {
            WebDriver driver = DriverManager.getDriver();
            if (driver != null && context.getCurrentScenario().getIsFailing()) {
                // Capture screenshot on failure
                try {
                    ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                    Gauge.writeMessage("Screenshot captured on failure");
                } catch (Exception e) {
                    System.err.println("Failed to capture screenshot: " + e.getMessage());
                }
            }
        } finally {
            DriverManager.quitDriver();
            System.out.println("Browser closed after scenario: " + context.getCurrentScenario().getName());
        }
    }
}


