package com.demoblaze.pages;

import com.demoblaze.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    private final WebDriver driver;

    private final By addToCartButton = By.xpath("//a[text()='Add to cart']");
    private final By productNameHeader = By.className("name");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addToCart() {
        WaitUtils.waitForElementClickable(driver, addToCartButton).click();
    }

    public String getProductName() {
        return WaitUtils.waitForElementVisible(driver, productNameHeader).getText();
    }

    public String getAlertTextAndAccept() {
        return WaitUtils.getAlertTextAndAccept(driver);
    }
}
