package com.osmosai.api.services;

import com.osmosai.api.modals.request.LeadCreateRequest;
import com.osmosai.api.modals.response.LeadCreateApiResponse;
import com.osmosai.api.modals.response.LeadCreateResponse;
import com.osmosai.api.modals.response.LeadGetResponse;

import java.util.Map;

public interface LeadService {

    public Map<String, LeadGetResponse> getLead();

    public Map<String, LeadGetResponse> getLeadWithParam(Map<String, Integer> params);

    public LeadCreateApiResponse createLead(LeadCreateRequest leadCreateRequest);

    public LeadCreateApiResponse createLeadError(LeadCreateRequest leadCreateRequest, int statusCode);

}
