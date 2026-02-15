package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.CartPage;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test(description = "Add multiple products and validate cart")
    public void testAddMultipleProducts() {
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.selectProduct("Samsung galaxy s6");
        productPage.addToCart();
        productPage.getAlertTextAndAccept();

        homePage.clickHome();
        homePage.selectProduct("Nokia lumia 1520");
        productPage.addToCart();
        productPage.getAlertTextAndAccept();

        homePage.clickCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 2);
    }

    @Test(description = "Remove product from cart")
    public void testRemoveProduct() {
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.selectProduct("Samsung galaxy s6");
        productPage.addToCart();
        productPage.getAlertTextAndAccept();

        homePage.clickCart();
        int initialCount = cartPage.getCartItemCount();
        cartPage.deleteItem("Samsung galaxy s6");

        Assert.assertEquals(cartPage.getCartItemCount(), initialCount - 1);
    }

    @Test(description = "Validate total price in cart")
    public void testCartTotalPrice() {
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);
        CartPage cartPage = new CartPage(driver);

        homePage.selectProduct("Samsung galaxy s6"); // $360
        productPage.addToCart();
        productPage.getAlertTextAndAccept();

        homePage.clickCart();
        String total = cartPage.getTotalPrice();
        Assert.assertFalse(total.isEmpty());
        Assert.assertEquals(total, "360");
    }
}
