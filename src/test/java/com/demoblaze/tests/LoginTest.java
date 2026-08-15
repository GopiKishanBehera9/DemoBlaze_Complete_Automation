package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoblaze.base.BaseClass;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.LoginPage;
import com.demoblaze.utils.ConfigReader;

public class LoginTest extends BaseClass {

    @Test(
        priority = 1,
        description = "Verify login modal is displayed"
    )
    public void verifyLoginModal() {

        HomePage homePage =
                new HomePage(driver);

        LoginPage loginPage =
                new LoginPage(driver);

        homePage.clickLogin();

        Assert.assertTrue(
                loginPage.isLoginModalDisplayed(),
                "Login modal is not displayed");
    }

    @Test(
        priority = 2,
        description = "Verify login with invalid credentials"
    )
    public void verifyInvalidLogin() {

        HomePage homePage =
                new HomePage(driver);

        LoginPage loginPage =
                new LoginPage(driver);

        homePage.clickLogin();

        loginPage.login(
                "invalid_user_123",
                "invalid_password_123");

        String error =
                loginPage.getErrorMessage();

        Assert.assertFalse(
                error.isEmpty(),
                "Expected login error message");
    }

    @Test(
        priority = 3,
        description = "Verify login with configured credentials"
    )
    public void verifyValidLogin() {

        HomePage homePage =
                new HomePage(driver);

        LoginPage loginPage =
                new LoginPage(driver);

        homePage.clickLogin();

        loginPage.login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));

        Assert.assertTrue(
                homePage.isUserLoggedIn(),
                "User login was unsuccessful");
    }
}