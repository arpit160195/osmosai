package com.osmosai.api.hooks;

import com.osmosai.api.factory.ServiceFactory;
import com.osmosai.api.services.AuthService;
import com.osmosai.api.services.LeadService;
import com.osmosai.api.utils.ConfigReader;
import com.thoughtworks.gauge.BeforeScenario;
import io.restassured.RestAssured;

public class BeforeScenarioHook {

    @BeforeScenario(tags = {"api"})
    public static void setupApiClient() {
        RestAssured.baseURI = ConfigReader.get("base.url");
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

}
