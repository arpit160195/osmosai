package com.osmosai.api.auth;

import com.osmosai.api.exceptions.AuthException;
import io.restassured.specification.RequestSpecification;

public class BearerTokenAuthStrategy implements AuthStrategy{

    private final String token;

    public BearerTokenAuthStrategy(String token){
        this.token = token;
    }

    @Override
    public void apply(RequestSpecification request){
        if(token.isEmpty()){
            throw new AuthException("Bearer token is missing");
        }

        request.header("Authorization",token);
    }

}
