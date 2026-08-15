package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;

    private WebDriverWait wait;

    private By usernameInput =
            By.id("loginusername");

    private By passwordInput =
            By.id("loginpassword");

    private By loginButton =
            By.xpath("//button[contains(text(),'Log in')]");

    private By errorMessage =
            By.id("errorl");

    private By loginModal =
            By.id("logInModal");

    public LoginPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15));
    }

    public void enterUsername(String username) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameInput))
                .clear();

        driver.findElement(usernameInput)
                .sendKeys(username);
    }

    public void enterPassword(String password) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        passwordInput))
                .clear();

        driver.findElement(passwordInput)
                .sendKeys(password);
    }

    public void clickLogin() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        loginButton))
                .click();
    }

    public void login(
            String username,
            String password) {

        enterUsername(username);

        enterPassword(password);

        clickLogin();
    }

    public boolean isLoginModalDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        loginModal))
                .isDisplayed();
    }

    public String getErrorMessage() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        errorMessage))
                .getText();
    }
}