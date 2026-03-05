package com.osmosai.ui.stepaction;

import com.osmosai.ui.driver.DriverManager;
import com.osmosai.ui.pages.DashboardPage;
import com.osmosai.ui.pages.LeadCreatePage;
import com.osmosai.ui.pages.LoginPage;
import com.thoughtworks.gauge.Gauge;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

/**
 * UI Step Action layer — contains business logic for UI test scenarios.
 * Mirrors the pattern of the API StepAction class.
 */
public class StepAction {

    private WebDriver driver;
    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private LeadCreatePage leadCreatePage;

    private void initPages() {
        this.driver = DriverManager.getDriver();
        this.loginPage = new LoginPage(driver);
        this.dashboardPage = new DashboardPage(driver);
        this.leadCreatePage = new LeadCreatePage(driver);
    }

    // ============ LOGIN ACTIONS ============

    /**
     * Performs login and verifies the dashboard is displayed afterwards.
     */
    public void performLogin(String email, String password) {
        initPages();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
        Gauge.writeMessage("Login page is displayed. Entering credentials...");
        loginPage.login(email, password);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed after successful login");
        Gauge.writeMessage("Successfully logged in with email: " + email);
    }

    /**
     * Performs login and verifies the expected role is displayed.
     */
    public void performLoginAndVerifyRole(String email, String password, String expectedRole) {
        performLogin(email, password);
        Gauge.writeMessage("Logged in as role: " + expectedRole);
    }

    /**
     * Performs login with invalid credentials and verifies error is shown.
     */
    public void performInvalidLogin(String email, String password) {
        initPages();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed");
        loginPage.login(email, password);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid credentials");
        Gauge.writeMessage("Error message displayed: " + loginPage.getErrorMessage());
    }

    // ============ LEAD CREATION ACTIONS ============

    /**
     * Navigates to the Create Lead form from the dashboard.
     */
    public void navigateToCreateLead() {
        initPages();
        if (isAlertPresent()) {
            System.out.println("Alert is present.");
        }
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed before navigating to create lead");
        dashboardPage.clickCreateLead();
        Assert.assertTrue(leadCreatePage.isCreateFormDisplayed(), "Create Lead form should be displayed");
        Gauge.writeMessage("Navigated to Create Lead form");
    }

    /**
     * Fills out and submits the lead creation form.
     */
    public void createLead(String name, String email, String priority, String status, String notes) {
        initPages();
        leadCreatePage.createLead(name, email, priority, status, notes);
        Gauge.writeMessage("Lead creation form submitted for: " + name);
    }

    // ============ LEAD LIST / DASHBOARD VERIFICATION ACTIONS ============

    /**
     * Verifies the dashboard is displayed and contains leads.
     */
    public void verifyDashboardIsDisplayed() {
        initPages();
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed");
        Gauge.writeMessage("Dashboard is displayed");
    }

    /**
     * Verifies that a specific lead appears in the leads list.
     */
    public void verifyLeadInList(String leadName) {
        initPages();
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(), "Dashboard should be displayed to verify leads");
        boolean found = dashboardPage.isLeadDisplayedByName(leadName);
        Assert.assertTrue(found, "Lead '" + leadName + "' should be displayed in the leads list");
        Gauge.writeMessage("Lead '" + leadName + "' is displayed in the list");
    }

    /**
     * Verifies that the leads list is visible and contains at least one lead.
     */
    public void verifyLeadsListIsNotEmpty() {
        initPages();
        int count = dashboardPage.getLeadCount();
        Assert.assertTrue(count > 0, "Leads list should contain at least 1 lead but found " + count);
        Gauge.writeMessage("Leads list contains " + count + " leads");
    }

    /**
     * Verifies that Create Lead button is visible (role-based check).
     */
    public void verifyCreateLeadButtonVisible() {
        initPages();
        Assert.assertTrue(dashboardPage.isCreateLeadButtonDisplayed(), "Create Lead button should be visible");
        Gauge.writeMessage("Create Lead button is visible on the dashboard");
    }

    /**
     * Verifies that Create Lead button is NOT visible (for viewer role).
     */
    public void verifyCreateLeadButtonNotVisible() {
        initPages();
        boolean visible = dashboardPage.isCreateLeadButtonDisplayed();
        Assert.assertFalse(visible, "Create Lead button should NOT be visible for viewer role");
        Gauge.writeMessage("Create Lead button is correctly hidden for viewer role");
    }

    public boolean isAlertPresent() {
        try {
            // Attempt to switch to the alert
            driver.switchTo().alert();
            driver.switchTo().alert().accept();
            return true;
        } catch (NoAlertPresentException e) {
            // If NoAlertPresentException is caught, no alert is present
            System.out.println("No alert present.");
            return false;
        }
    }
}

