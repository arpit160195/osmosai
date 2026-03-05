package com.osmosai.ui.pages;

import com.osmosai.ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Page Object for the Create Lead page / dialog.
 * Handles the lead creation form which may be a separate page or a modal dialog.
 */
public class LeadCreatePage extends BasePage {

    // ============ LOCATORS ============
    private static final By NAME_INPUT = By.xpath("//input[@id='create-name']");
    private static final By EMAIL_INPUT = By.xpath("//input[@id='create-email']");
    private static final By PHONE_INPUT = By.xpath("//input[@id='create-phone']");
    private static final By COMPANY_INPUT = By.xpath("//input[@id='create-company']");
    private static final By JOB_TITLE_INPUT = By.xpath("//input[@id='create-job-title']");
    private static final By NOTES_INPUT = By.xpath("//input[@id='create-notes']");

    // Dropdowns / Select elements (could be native select or custom components)
    private static final By PRIORITY_TRIGGER = By.xpath("//button[@id='create-priority']/following-sibling::select");
    private static final By STATUS_TRIGGER = By.xpath("//button[@id='create-status']/following-sibling::select");
    private static final By SUBMIT_BUTTON = By.xpath("//button[@data-testid='create-form-submit-btn']");
    private static final By SUCCESS_MESSAGE = By.xpath("//div[@class='text-sm font-semibold' and contains(text(), 'Success')]");

    public LeadCreatePage(WebDriver driver) {
        super(driver);
    }

    // ============ ACTIONS ============

    public void enterName(String name) {

        type(NAME_INPUT, name);
    }

    public void enterEmail(String email) {
        type(EMAIL_INPUT, email);
    }

    public void enterPhone(String phone) {
        if (isElementPresent(PHONE_INPUT)) {
            type(PHONE_INPUT, phone);
        }
    }

    public void enterCompany(String company) {
        if (isElementPresent(COMPANY_INPUT)) {
            type(COMPANY_INPUT, company);
        }
    }

    public void enterJobTitle(String jobTitle) {
        if (isElementPresent(JOB_TITLE_INPUT)) {
            type(JOB_TITLE_INPUT, jobTitle);
        }
    }

    public void enterNotes(String notes) {
        if (isElementPresent(NOTES_INPUT)) {
            type(NOTES_INPUT, notes);
        }
    }

    /**
     * Selects a value from a dropdown. Handles both native <select> and custom React dropdown triggers.
     */
    public void selectDropdownValue(By triggerLocator, String value) {
        try {
            WebElement trigger = waitForClickable(triggerLocator);
            String tagName = trigger.getTagName().toLowerCase();

            if ("select".equals(tagName)) {
                // Native select element
                new org.openqa.selenium.support.ui.Select(trigger).selectByVisibleText(value);
            } else {
                // Custom dropdown (e.g., shadcn/radix) — click trigger, then click option
                trigger.click();
                Thread.sleep(500); // Wait for dropdown animation
                By optionLocator = By.xpath(
                        "//*[@role='option'][contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" +
                        value.toLowerCase() + "')] " +
                        "| //li[contains(translate(., 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '" +
                        value.toLowerCase() + "')] " +
                        "| //*[@data-value='" + value + "']");
                click(optionLocator);
            }
        } catch (Exception e) {
            System.out.println("Warning: Could not select dropdown value '" + value + "': " + e.getMessage());
        }
    }

    public void selectPriority(String priority) {
        selectDropdownValue(PRIORITY_TRIGGER, priority);
    }

    public void selectStatus(String status) {
        selectDropdownValue(STATUS_TRIGGER, status);
    }

    public void clickSubmit() {
        click(SUBMIT_BUTTON);
    }

    /**
     * Fills out the lead creation form and submits it.
     */
    public void createLead(String name, String email, String priority, String status, String notes) {
        waitForPageLoad();
        enterName(name);
        enterEmail(email);
        selectPriority(priority);
        selectStatus(status);
        enterNotes(notes);
        clickSubmit();
    }

    // ============ VERIFICATIONS ============

    public boolean isCreateFormDisplayed() {
        return isDisplayed(NAME_INPUT);
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return isDisplayed(SUCCESS_MESSAGE);
        } catch (Exception e) {
            return false;
        }
    }
}



