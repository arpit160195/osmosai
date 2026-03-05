package com.osmosai.api.services.impl;

import com.osmosai.api.base.BaseApiClient;
import com.osmosai.api.factory.AuthStrategyFactory;
import com.osmosai.api.modals.request.LeadCreateRequest;
import com.osmosai.api.modals.response.LeadCreateApiResponse;
import com.osmosai.api.modals.response.LeadCreateResponse;
import com.osmosai.api.modals.response.LeadGetResponse;
import com.osmosai.api.modals.response.LeadsGetApiResponse;
import com.osmosai.api.services.LeadService;

import java.util.HashMap;
import java.util.Map;

public class LeadServiceImpl extends BaseApiClient implements LeadService {

    public LeadServiceImpl(String bearer) {
        super(AuthStrategyFactory.getAuthStrategy(bearer));
    }

    @Override
    public Map<String, LeadGetResponse> getLead() {
        LeadsGetApiResponse response =  get("/leads", LeadsGetApiResponse.class);
        Map<String, LeadGetResponse> leadsMap = new HashMap<>();
        if (response.getLeads() != null) {
            response.getLeads().forEach(lead -> {
                leadsMap.put(lead.getId(), lead);
            });
        }
        return leadsMap;
    }

    @Override
    public Map<String, LeadGetResponse> getLeadWithParam(Map<String, Integer> params) {
        LeadsGetApiResponse response = getWithParams("/leads", params, LeadsGetApiResponse.class);
        Map<String, LeadGetResponse> leadsMap = new HashMap<>();
        if (response.getLeads() != null) {
            response.getLeads().forEach(lead -> {
                leadsMap.put(lead.getId(), lead);
            });
        }
        return leadsMap;
    }

    @Override
    public LeadCreateApiResponse createLead(LeadCreateRequest leadCreateRequest) {
        return postWithCredWithResourceCreate("/leads", leadCreateRequest, LeadCreateApiResponse.class);
    }

    @Override
    public LeadCreateApiResponse createLeadError(LeadCreateRequest leadCreateRequest, int statusCode) {
        return postWithCredErrored("/leads", leadCreateRequest, LeadCreateApiResponse.class, statusCode);
    }

}
