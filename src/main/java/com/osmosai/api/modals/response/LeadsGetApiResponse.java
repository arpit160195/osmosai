package com.osmosai.api.modals.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LeadsGetApiResponse {

    @JsonProperty("success")
    private boolean success;
    @JsonProperty("leads")
    private List<LeadGetResponse> leads;
    @JsonProperty("total")
    private int total;
    @JsonProperty("page")
    private int page;

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    @JsonProperty("pageSize")
    private int pageSize;

    public List<LeadGetResponse> getLeads() {
        return leads;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setLeads(List<LeadGetResponse> leads) {
        this.leads = leads;
    }

    public boolean isSuccess() {
        return success;
    }
}
