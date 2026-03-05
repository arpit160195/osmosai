package com.osmosai.ui.pages;

import com.osmosai.ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Page Object for the Dashboard / Lead List page.
 * Displayed after successful login — shows all leads in a table or card layout.
 */
public class DashboardPage extends BasePage {

    // ============ LOCATORS ============
    private static final By DASHBOARD_HEADING = By.cssSelector("h1, h2, [data-testid='dashboard-title']");
    private static final By LEAD_TABLE = By.cssSelector("table, [role='table']");
    private static final By LEAD_ROWS = By.cssSelector("table tbody tr, [role='row']");
    private static final By CREATE_LEAD_BUTTON = By.xpath("//button[@data-testid='leads-create-new-btn'] " );
    private static final By LOGOUT_BUTTON = By.xpath("//button[@data-testid='leads-logout-btn']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // ============ ACTIONS ============

    public void clickCreateLead() {
        click(CREATE_LEAD_BUTTON);
    }

    public void clickLogout() {
        click(LOGOUT_BUTTON);
    }

    // ============ VERIFICATIONS ============

    public boolean isDashboardDisplayed() {
        try {
            waitForPageLoad();
            // Dashboard is displayed when we can see leads or a dashboard heading
            return isDisplayed(DASHBOARD_HEADING) || isDisplayed(LEAD_TABLE);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLeadTableDisplayed() {
        return isDisplayed(LEAD_TABLE);
    }

    /**
     * Checks if a lead with the given name appears anywhere in the page content.
     */
    public boolean isLeadDisplayedByName(String leadName) {
        try {
            By leadLocator = By.xpath("//td[contains(text(), '" + leadName + "')]");
            return isDisplayed(leadLocator);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets the count of lead rows displayed in the table.
     */
    public int getLeadCount() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(LEAD_ROWS));
            List<WebElement> rows = driver.findElements(LEAD_ROWS);
            return rows.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public String getDashboardHeading() {
        return getText(DASHBOARD_HEADING);
    }

    public boolean isCreateLeadButtonDisplayed() {
        return isDisplayed(CREATE_LEAD_BUTTON);
    }
}


