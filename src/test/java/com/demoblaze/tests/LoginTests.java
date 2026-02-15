package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(description = "Valid login")
    public void testValidLogin() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickLogin();
        loginPage.login("admin", "admin");

        Assert.assertTrue(homePage.isLoginLinkVisible());
    }

    @Test(description = "Login with invalid username")
    public void testInvalidUsername() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickLogin();
        loginPage.login("invalid_user_123456", "admin");

        String alertText = loginPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "User does not exist.");
    }

    @Test(description = "Login with invalid password")
    public void testInvalidPassword() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickLogin();
        loginPage.login("admin", "wrong_password");

        String alertText = loginPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Wrong password.");
    }

    @Test(description = "Login with empty fields")
    public void testEmptyLoginFields() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickLogin();
        loginPage.login("", "");

        String alertText = loginPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Please fill out Username and Password.");
    }
}
