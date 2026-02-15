package com.demoblaze.pages;

import com.demoblaze.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;

    private final By usernameField = By.id("loginusername");
    private final By passwordField = By.id("loginpassword");
    private final By loginButton = By.xpath("//button[text()='Log in']");
    private final By closeButton = By.xpath("//div[@id='logInModal']//button[text()='Close']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String username, String password) {
        WaitUtils.waitForElementVisible(driver, usernameField).sendKeys(username);
        WaitUtils.waitForElementVisible(driver, passwordField).sendKeys(password);
        WaitUtils.waitForElementClickable(driver, loginButton).click();
    }

    public String getAlertTextAndAccept() {
        return WaitUtils.getAlertTextAndAccept(driver);
    }

    public void closeLoginModal() {
        WaitUtils.waitForElementClickable(driver, closeButton).click();
    }
}
