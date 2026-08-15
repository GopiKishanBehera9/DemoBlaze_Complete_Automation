package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoblaze.base.BaseClass;
import com.demoblaze.pages.HomePage;

public class HomePageTest extends BaseClass {

    @Test(
        description = "Verify DemoBlaze home page title"
    )
    public void verifyHomePageTitle() {

        HomePage homePage =
                new HomePage(driver);

        String title =
                homePage.getPageTitle();

        Assert.assertEquals(
                title,
                "STORE",
                "Incorrect page title");
    }

    @Test(
        description = "Verify Phones category"
    )
    public void verifyPhonesCategory() {

        HomePage homePage =
                new HomePage(driver);

        homePage.clickPhones();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("demoblaze"),
                "User is not on DemoBlaze");
    }

    @Test(
        description = "Verify Laptops category"
    )
    public void verifyLaptopsCategory() {

        HomePage homePage =
                new HomePage(driver);

        homePage.clickLaptops();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("demoblaze"),
                "User is not on DemoBlaze");
    }

    @Test(
        description = "Verify Monitors category"
    )
    public void verifyMonitorsCategory() {

        HomePage homePage =
                new HomePage(driver);

        homePage.clickMonitors();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("demoblaze"),
                "User is not on DemoBlaze");
    }
}