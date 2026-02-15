package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTests extends BaseTest {

    @Test(description = "Select category and verify products")
    public void testSelectCategory() {
        HomePage homePage = new HomePage(driver);
        homePage.selectCategory("Laptops");
        homePage.selectProduct("Sony vaio i5");
        ProductPage productPage = new ProductPage(driver);
        Assert.assertEquals(productPage.getProductName(), "Sony vaio i5");
    }

    @Test(description = "Open product details page")
    public void testProductDetails() {
        HomePage homePage = new HomePage(driver);
        homePage.selectProduct("Samsung galaxy s6");
        ProductPage productPage = new ProductPage(driver);
        Assert.assertEquals(productPage.getProductName(), "Samsung galaxy s6");
    }

    @Test(description = "Add product to cart")
    public void testAddToCart() {
        HomePage homePage = new HomePage(driver);
        homePage.selectProduct("Samsung galaxy s6");
        ProductPage productPage = new ProductPage(driver);
        productPage.addToCart();
        String alertText = productPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Product added");
    }

    @Test(description = "Add same product multiple times")
    public void testAddDuplicateProduct() {
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = new ProductPage(driver);

        homePage.selectProduct("Nokia lumia 1520");
        productPage.addToCart();
        productPage.getAlertTextAndAccept();

        productPage.addToCart();
        String alertText = productPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Product added");
    }
}
