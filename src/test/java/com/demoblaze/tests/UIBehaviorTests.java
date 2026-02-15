package com.demoblaze.tests;

import com.demoblaze.base.BaseTest;
import com.demoblaze.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UIBehaviorTests extends BaseTest {

    @Test(description = "Validate page refresh behavior")
    public void testPageRefresh() {
        HomePage homePage = new HomePage(driver);
        homePage.selectCategory("Laptops");
        driver.navigate().refresh();
        Assert.assertTrue(homePage.isLoginLinkVisible());
    }

}
