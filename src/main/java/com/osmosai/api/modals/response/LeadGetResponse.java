package com.osmosai.api.modals.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class LeadGetResponse {

    @JsonProperty("id")
    private String id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("email")
    private String email;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("company")
    private String company;
    @JsonProperty("jobTitle")
    private String jobTitle;
    @JsonProperty("industry")
    private String industry;

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDealValue(int dealValue) {
        this.dealValue = dealValue;
    }

    public void setExpectedCloseDate(String expectedCloseDate) {
        this.expectedCloseDate = expectedCloseDate;
    }

    public void setFollowUpDate(String followUpDate) {
        this.followUpDate = followUpDate;
    }

    public void setQualified(boolean qualified) {
        isQualified = qualified;
    }

    public void setEmailOptIn(boolean emailOptIn) {
        this.emailOptIn = emailOptIn;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    @JsonProperty("source")
    private String source;
    @JsonProperty("priority")
    private String priority;
    @JsonProperty("status")
    private String status;
    @JsonProperty("dealValue")
    private int dealValue;
    @JsonProperty("expectedCloseDate")
    private String expectedCloseDate;
    @JsonProperty("followUpDate")
    private String followUpDate;
    @JsonProperty("isQualified")
    private boolean isQualified;
    @JsonProperty("emailOptIn")
    private boolean emailOptIn;
    @JsonProperty("notes")
    private String notes;
    @JsonProperty("createdAt")
    private String createdAt;
    @JsonProperty("updatedAt")
    private String updatedAt;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getCompany() {
        return company;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getIndustry() {
        return industry;
    }

    public String getSource() {
        return source;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public int getDealValue() {
        return dealValue;
    }

    public String getExpectedCloseDate() {
        return expectedCloseDate;
    }

    public String getFollowUpDate() {
        return followUpDate;
    }

    public boolean isQualified() {
        return isQualified;
    }

    public boolean isEmailOptIn() {
        return emailOptIn;
    }

    public String getNotes() {
        return notes;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

}
