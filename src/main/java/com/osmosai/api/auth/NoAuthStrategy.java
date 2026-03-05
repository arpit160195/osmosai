package com.osmosai.api.auth;

import io.restassured.specification.RequestSpecification;

public class NoAuthStrategy implements AuthStrategy{

    @Override
    public void apply(RequestSpecification request){}
}
