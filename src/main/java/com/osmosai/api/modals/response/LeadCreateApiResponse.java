package com.osmosai.api.modals.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LeadCreateApiResponse {

    @JsonProperty("success")
    private boolean success;
    @JsonProperty("lead")
    private LeadCreateResponse lead;
    @JsonProperty("error")
    private String error;

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public LeadCreateResponse getLead() {
        return lead;
    }

    public void setLead(LeadCreateResponse lead) {
        this.lead = lead;
    }
}
