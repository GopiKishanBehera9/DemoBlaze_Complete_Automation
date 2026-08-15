package com.demoblaze.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.demoblaze.base.BaseClass;
import com.demoblaze.pages.HomePage;
import com.demoblaze.pages.LoginPage;
import com.demoblaze.utils.ConfigReader;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.Story;

import static io.qameta.allure.SeverityLevel.CRITICAL;
import static io.qameta.allure.SeverityLevel.NORMAL;

@Owner("Gopi Kishan")
@Feature("Login")
@Story("Authentication")
public class LoginPageTest extends BaseClass {

    @Test(
        priority = 1,
        description = "Verify login modal is displayed"
    )
    @Description(
        "Verify that the DemoBlaze login modal is displayed "
        + "when the user clicks the Login link."
    )
    @Severity(NORMAL)
    public void verifyLoginModal() {

        Allure.getLifecycle().updateTestCase(
                result -> result.setName(
                        "TC_LOGIN_001 - Verify Login Modal"));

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
    @Description(
        "Verify that DemoBlaze displays an error message "
        + "when invalid username and password are provided."
    )
    @Severity(CRITICAL)
    public void verifyInvalidLogin() {

        Allure.getLifecycle().updateTestCase(
                result -> result.setName(
                        "TC_LOGIN_002 - Verify Invalid Login"));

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
    @Description(
        "Verify that a registered DemoBlaze user can successfully "
        + "login using configured credentials."
    )
    @Severity(CRITICAL)
    public void verifyValidLogin() {

        Allure.getLifecycle().updateTestCase(
                result -> result.setName(
                        "TC_LOGIN_003 - Verify Valid Login"));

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