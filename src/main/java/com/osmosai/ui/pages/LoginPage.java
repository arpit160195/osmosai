package com.osmosai.ui.pages;

import com.osmosai.ui.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

/**
 * Page Object for the Login page.
 * URL: https://v0-lead-manager-app.vercel.app
 */
public class LoginPage extends BasePage {

    // ============ LOCATORS ============
    private static final By EMAIL_INPUT = By.xpath("//input[@id='email']");
    private static final By PASSWORD_INPUT = By.xpath("//input[@id='password']");
    private static final By LOGIN_BUTTON =By.xpath("//button[@data-testid='login-submit-btn']");
    private static final By ERROR_MESSAGE = By.cssSelector("p[data-testid='login-email-error'], div[data-testid='login-error-message']");
    private static final By PAGE_HEADING = By.cssSelector("h1, h2");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ============ ACTIONS ============

    public void enterEmail(String email) {
        type(EMAIL_INPUT, email);
    }

    public void enterPassword(String password) {
        type(PASSWORD_INPUT, password);
    }

    public void clickLoginButton() {
        click(LOGIN_BUTTON);
    }

    /**
     * Performs complete login with email and password.
     */
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    // ============ VERIFICATIONS ============

    public boolean isLoginPageDisplayed() {
        return isDisplayed(EMAIL_INPUT) && isDisplayed(PASSWORD_INPUT);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(ERROR_MESSAGE);
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public String getPageHeading() {
        return getText(PAGE_HEADING);
    }

}

