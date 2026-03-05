package com.osmosai.api.services.impl;

import com.osmosai.api.base.BaseApiClient;
import com.osmosai.api.factory.AuthStrategyFactory;
import com.osmosai.api.modals.request.LeadLoginRequest;
import com.osmosai.api.modals.response.LoginResponse;
import com.osmosai.api.services.AuthService;

public class AuthServiceImpl extends BaseApiClient implements AuthService {

    public AuthServiceImpl(String bearer) {
        super(AuthStrategyFactory.getAuthStrategy(bearer));
    }

    @Override
    public LoginResponse login(LeadLoginRequest loginBody) {
        return postWithCredWithNoResourceCreate("/login", loginBody, LoginResponse.class);
    }

    @Override
    public LoginResponse loginError(LeadLoginRequest loginBody, int statusCode) {
        return postWithCredErrored("/login", loginBody, LoginResponse.class, statusCode);
    }

}
