package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private WebDriver driver;

    private WebDriverWait wait;

    // Locators
    private By homeLink =
            By.xpath("//a[contains(text(),'Home')]");

    private By contactLink =
            By.xpath("//a[contains(text(),'Contact')]");

    private By aboutUsLink =
            By.xpath("//a[contains(text(),'About us')]");

    private By cartLink =
            By.id("cartur");

    private By loginLink =
            By.id("login2");

    private By signUpLink =
            By.id("signin2");

    private By logoutLink =
            By.id("logout2");

    private By usernameDisplay =
            By.id("nameofuser");

    private By phonesCategory =
            By.xpath("//a[normalize-space()='Phones']");

    private By laptopsCategory =
            By.xpath("//a[normalize-space()='Laptops']");

    private By monitorsCategory =
            By.xpath("//a[normalize-space()='Monitors']");

    public HomePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15));
    }

    public void clickHome() {

        wait.until(
                ExpectedConditions.elementToBeClickable(homeLink))
                .click();
    }

    public void clickContact() {

        wait.until(
                ExpectedConditions.elementToBeClickable(contactLink))
                .click();
    }

    public void clickAboutUs() {

        wait.until(
                ExpectedConditions.elementToBeClickable(aboutUsLink))
                .click();
    }

    public void clickCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(cartLink))
                .click();
    }

    public void clickLogin() {

        wait.until(
                ExpectedConditions.elementToBeClickable(loginLink))
                .click();
    }

    public void clickSignUp() {

        wait.until(
                ExpectedConditions.elementToBeClickable(signUpLink))
                .click();
    }

    public void clickLogout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(logoutLink))
                .click();
    }

    public void clickPhones() {

        wait.until(
                ExpectedConditions.elementToBeClickable(phonesCategory))
                .click();
    }

    public void clickLaptops() {

        wait.until(
                ExpectedConditions.elementToBeClickable(laptopsCategory))
                .click();
    }

    public void clickMonitors() {

        wait.until(
                ExpectedConditions.elementToBeClickable(monitorsCategory))
                .click();
    }

    public boolean isUserLoggedIn() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameDisplay))
                .isDisplayed();
    }

    public String getLoggedInUsername() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameDisplay))
                .getText();
    }

    public String getPageTitle() {

        return driver.getTitle();
    }
}