package com.osmosai.ui.hooks;

import com.osmosai.api.utils.ConfigReader;
import com.osmosai.ui.driver.DriverManager;
import com.thoughtworks.gauge.BeforeScenario;

/**
 * Runs before each UI scenario — launches browser and navigates to the application URL.
 */
public class UIBeforeScenarioHook {

    @BeforeScenario(tags = {"ui"})
    public void setupBrowser() {
        DriverManager.initDriver();
        String baseUrl = ConfigReader.get("ui.base.url");
        DriverManager.getDriver().get(baseUrl);
        System.out.println("Browser launched and navigated to: " + baseUrl);
    }
}

