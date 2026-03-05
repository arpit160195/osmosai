package com.osmosai.api.factory;

import com.osmosai.api.services.AuthService;
import com.osmosai.api.services.LeadService;
import com.osmosai.api.services.impl.AuthServiceImpl;
import com.osmosai.api.services.impl.LeadServiceImpl;

public final class ServiceFactory {
    private ServiceFactory() { }

    public static synchronized LeadService getLeadService(String bearer) {
        return new LeadServiceImpl(bearer);
    }

    public static synchronized AuthService getAuthService(String bearer) {
        return new AuthServiceImpl(bearer);
    }
}
