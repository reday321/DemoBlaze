package com.demoblaze.pages;

import com.demoblaze.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    private final WebDriver driver;

    private final By placeOrderButton = By.xpath("//button[text()='Place Order']");
    private final By cartItems = By.xpath("//tbody[@id='tbodyid']/tr");
    private final By totalPrice = By.id("totalp");

    // Place Order Modal
    private final By nameField = By.id("name");
    private final By countryField = By.id("country");
    private final By cityField = By.id("city");
    private final By cardField = By.id("card");
    private final By monthField = By.id("month");
    private final By yearField = By.id("year");
    private final By purchaseButton = By.xpath("//button[text()='Purchase']");
    private final By successMessage = By.xpath("//h2[text()='Thank you for your purchase!']");
    private final By okButton = By.xpath("//button[text()='OK']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickPlaceOrder() {
        WaitUtils.waitForElementClickable(driver, placeOrderButton).click();
    }

    public int getCartItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }

    public void deleteItem(String productName) {
        By deleteLink = By.xpath("//td[text()='" + productName + "']/following-sibling::td/a[text()='Delete']");
        WaitUtils.waitForElementClickable(driver, deleteLink).click();
        WaitUtils.waitForElementInvisibility(driver, deleteLink);
    }

    public String getTotalPrice() {
        return WaitUtils.waitForElementVisible(driver, totalPrice).getText();
    }

    public void fillOrderDetails(String name, String country, String city, String card, String month, String year) {
        WaitUtils.waitForElementVisible(driver, nameField).sendKeys(name);
        WaitUtils.waitForElementVisible(driver, countryField).sendKeys(country);
        WaitUtils.waitForElementVisible(driver, cityField).sendKeys(city);
        WaitUtils.waitForElementVisible(driver, cardField).sendKeys(card);
        WaitUtils.waitForElementVisible(driver, monthField).sendKeys(month);
        WaitUtils.waitForElementVisible(driver, yearField).sendKeys(year);
    }

    public void clickPurchase() {
        WaitUtils.waitForElementClickable(driver, purchaseButton).click();
    }

    public boolean isPurchaseSuccessful() {
        return WaitUtils.waitForElementVisible(driver, successMessage).isDisplayed();
    }

    public void clickOk() {
        WaitUtils.waitForElementClickable(driver, okButton).click();
    }

    public String getAlertTextAndAccept() {
        return WaitUtils.getAlertTextAndAccept(driver);
    }
}
