package com.demoblaze.pages;

import com.demoblaze.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage {
    private final WebDriver driver;

    private final By usernameField = By.id("sign-username");
    private final By passwordField = By.id("sign-password");
    private final By signupButton = By.xpath("//button[text()='Sign up']");

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    public void signup(String username, String password) {
        WaitUtils.waitForElementVisible(driver, usernameField).sendKeys(username);
        WaitUtils.waitForElementVisible(driver, passwordField).sendKeys(password);
        WaitUtils.waitForElementClickable(driver, signupButton).click();
    }

    public String getAlertTextAndAccept() {
        return WaitUtils.getAlertTextAndAccept(driver);
    }
}
