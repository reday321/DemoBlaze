package com.demoblaze.pages;

import com.demoblaze.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;

    private final By loginLink = By.id("login2");
    private final By signupLink = By.id("signin2");
    private final By cartLink = By.id("cartur");
    private final By homeLink = By.xpath("//a[contains(text(),'Home')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLogin() {
        WaitUtils.waitForElementClickable(driver, loginLink).click();
    }

    public void clickSignup() {
        WaitUtils.waitForElementClickable(driver, signupLink).click();
    }

    public void clickCart() {
        WaitUtils.waitForElementClickable(driver, cartLink).click();
    }

    public void clickHome() {
        WaitUtils.waitForElementClickable(driver, homeLink).click();
    }

    public void selectCategory(String category) {
        By categoryLocator = By.xpath("//a[@id='itemc' and text()='" + category + "']");
        WaitUtils.waitForElementClickable(driver, categoryLocator).click();
    }

    public void selectProduct(String productName) {
        By productLocator = By.xpath("//a[text()='" + productName + "']");
        WaitUtils.waitForElementClickable(driver, productLocator).click();
    }

    public boolean isLoginLinkVisible() {
        return WaitUtils.waitForElementVisible(driver, loginLink).isDisplayed();
    }
}
