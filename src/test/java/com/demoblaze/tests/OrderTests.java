package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderTests extends BaseTest {

    @Test(description = "Place order with valid data")
    public void testPlaceOrderValid() {
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.selectProduct("Samsung galaxy s6");
        productPage.addToCart();
        productPage.getAlertTextAndAccept();

        homePage.clickCart();
        cartPage.clickPlaceOrder();
        cartPage.fillOrderDetails("John Doe", "USA", "New York", "123456789", "12", "2025");
        cartPage.clickPurchase();

        Assert.assertTrue(cartPage.isPurchaseSuccessful());
        cartPage.clickOk();
    }

    @Test(description = "Place order with missing mandatory fields")
    public void testPlaceOrderMissingFields() {
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.selectProduct("Samsung galaxy s6");
        productPage.addToCart();
        productPage.getAlertTextAndAccept();

        homePage.clickCart();
        cartPage.clickPlaceOrder();
        cartPage.fillOrderDetails("", "", "", "", "", "");
        cartPage.clickPurchase();

        String alertText = cartPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Please fill out Name and Creditcard.");
    }

    @Test(description = "Cancel order by closing modal")
    public void testCancelOrder() {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.clickCart();
        cartPage.clickPlaceOrder();
        homePage.clickHome();
        Assert.assertTrue(homePage.isLoginLinkVisible());
    }
}
