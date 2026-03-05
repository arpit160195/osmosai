package com.osmosai.api.services;

import com.osmosai.api.modals.request.LeadLoginRequest;
import com.osmosai.api.modals.response.LoginResponse;

public interface AuthService {

    LoginResponse login(LeadLoginRequest loginBody);

    LoginResponse loginError(LeadLoginRequest loginBody, int statusCode);

}
