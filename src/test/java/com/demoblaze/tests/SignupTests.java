package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.SignupPage;
import com.demoblaze.utils.TestDataUtil;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignupTests extends BaseTest {

    @Test(description = "Valid signup with new user")
    public void testValidSignup() {
        HomePage homePage = new HomePage(driver);
        SignupPage signupPage = new SignupPage(driver);

        homePage.clickSignup();
        String username = TestDataUtil.getRandomUsername();
        logger.info("Signing up with username: " + username);
        signupPage.signup(username, "password123");

        String alertText = signupPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Sign up successful.");
    }

    @Test(description = "Signup with existing username")
    public void testSignupExistingUser() {
        HomePage homePage = new HomePage(driver);
        SignupPage signupPage = new SignupPage(driver);

        homePage.clickSignup();
        signupPage.signup("admin", "admin");

        String alertText = signupPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "This user already exist.");
    }

    @Test(description = "Signup with empty username")
    public void testSignupEmptyUsername() {
        HomePage homePage = new HomePage(driver);
        SignupPage signupPage = new SignupPage(driver);

        homePage.clickSignup();
        signupPage.signup("", "password123");

        String alertText = signupPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Please fill out Username and Password.");
    }

    @Test(description = "Signup with empty password")
    public void testSignupEmptyPassword() {
        HomePage homePage = new HomePage(driver);
        SignupPage signupPage = new SignupPage(driver);

        homePage.clickSignup();
        signupPage.signup(TestDataUtil.getRandomUsername(), "");

        String alertText = signupPage.getAlertTextAndAccept();
        Assert.assertEquals(alertText, "Please fill out Username and Password.");
    }

    @Test(description = "Signup with special characters in username")
    public void testSignupSpecialChars() {
        HomePage homePage = new HomePage(driver);
        SignupPage signupPage = new SignupPage(driver);

        homePage.clickSignup();
        String username = "!@#$%^&*()";
        signupPage.signup(username, "password123");

        String alertText = signupPage.getAlertTextAndAccept();
        Assert.assertTrue(alertText.contains("successful") || alertText.contains("exist"));
    }
}
