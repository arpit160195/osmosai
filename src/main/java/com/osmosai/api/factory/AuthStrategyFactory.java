package com.osmosai.api.factory;

import com.osmosai.api.auth.*;
import com.osmosai.api.utils.ConfigReader;

public class AuthStrategyFactory {

    public static AuthStrategy getAuthStrategy(String bearer) {

        String authType = ConfigReader.get("auth.type");

        // Use NoAuthStrategy if auth type is empty OR if bearer token is null/empty
        if (authType.isEmpty() || bearer == null || bearer.isEmpty()) {
            return new NoAuthStrategy();
        }
        return new BearerTokenAuthStrategy(bearer);


    }

}
