package com.osmosai.api.base;

import com.osmosai.api.utils.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class RequestSpecFactory {

    public static RequestSpecification getRequestSpec() {
        return given()
                .baseUri(ConfigReader.get("base.url"))
                .contentType(ContentType.JSON)
                .log().all();
    }
}
