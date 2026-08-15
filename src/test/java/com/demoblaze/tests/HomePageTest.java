package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoblaze.base.BaseClass;
import com.demoblaze.pages.HomePage;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;

import static io.qameta.allure.SeverityLevel.NORMAL;

@Owner("Gopi Kishan")
@Feature("Home Page")
@Story("Product Categories")
public class HomePageTest extends BaseClass {

    @Test(
        description = "Verify DemoBlaze home page title"
    )
    @Description(
        "Verify that DemoBlaze home page displays the correct title."
    )
    @Severity(NORMAL)
    public void verifyHomePageTitle() {

        Allure.getLifecycle().updateTestCase(
                result -> result.setName(
                        "TC_HOME_001 - Verify Home Page Title"));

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
    @Description(
        "Verify that the Phones category can be selected successfully."
    )
    @Severity(NORMAL)
    public void verifyPhonesCategory() {

        Allure.getLifecycle().updateTestCase(
                result -> result.setName(
                        "TC_HOME_002 - Verify Phones Category"));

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
    @Description(
        "Verify that the Laptops category can be selected successfully."
    )
    @Severity(NORMAL)
    public void verifyLaptopsCategory() {

        Allure.getLifecycle().updateTestCase(
                result -> result.setName(
                        "TC_HOME_003 - Verify Laptops Category"));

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
    @Description(
        "Verify that the Monitors category can be selected successfully."
    )
    @Severity(NORMAL)
    public void verifyMonitorsCategory() {

        Allure.getLifecycle().updateTestCase(
                result -> result.setName(
                        "TC_HOME_004 - Verify Monitors Category"));

        HomePage homePage =
                new HomePage(driver);

        homePage.clickMonitors();

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("demoblaze"),
                "User is not on DemoBlaze");
    }
}