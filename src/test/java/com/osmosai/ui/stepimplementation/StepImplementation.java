package com.osmosai.ui.stepimplementation;

import com.osmosai.ui.stepaction.StepAction;
import com.thoughtworks.gauge.Step;

/**
 * Gauge Step Implementation for UI automation.
 * Delegates all business logic to StepAction — mirrors the API StepImplementation pattern.
 */
public class StepImplementation {

    private final StepAction action = new StepAction();

    // ============ LOGIN STEPS ============

    @Step("User logs in with email <email> and password <password>")
    public void userLogin(String email, String password) {
        action.performLogin(email, password);
    }

    @Step("User logs in with email <email> and password <password> as <role>")
    public void userLoginWithRole(String email, String password, String role) {
        action.performLoginAndVerifyRole(email, password, role);
    }

    @Step("User tries to login with invalid email <email> and password <password>")
    public void userInvalidLogin(String email, String password) {
        action.performInvalidLogin(email, password);
    }

    // ============ LEAD CREATION STEPS ============

    @Step("User navigates to create lead page")
    public void navigateToCreateLead() {
        action.navigateToCreateLead();
    }

    @Step("User creates a new lead with name <name> email <email> priority <priority> status <status> and notes <notes>")
    public void createLead(String name, String email, String priority, String status, String notes) {
        action.createLead(name, email, priority, status, notes);
    }

    // ============ DASHBOARD / LEAD LIST STEPS ============

    @Step("User should see the dashboard")
    public void verifyDashboard() {
        action.verifyDashboardIsDisplayed();
    }

    @Step("User should see lead <leadName> in the leads list")
    public void verifyLeadInList(String leadName) {
        action.verifyLeadInList(leadName);
    }

    @Step("User should see leads in the list")
    public void verifyLeadsList() {
        action.verifyLeadsListIsNotEmpty();
    }

    @Step("User should see the create lead button")
    public void verifyCreateLeadButton() {
        action.verifyCreateLeadButtonVisible();
    }

    @Step("User should not see the create lead button")
    public void verifyCreateLeadButtonHidden() {
        action.verifyCreateLeadButtonNotVisible();
    }
}

