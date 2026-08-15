package com.demoblaze.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    private WebDriverWait wait;

    public WaitUtils(WebDriver driver) {

        int timeout = Integer.parseInt(
                ConfigReader.get("explicit.wait"));

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(timeout));
    }

    // Wait until element is visible
    public WebElement waitForElementVisible(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait until element is clickable
    public WebElement waitForElementClickable(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator));
    }

    // Wait until element is present in DOM
    public WebElement waitForElementPresent(By locator) {

        return wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Wait until element disappears
    public boolean waitForElementInvisible(By locator) {

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Wait until URL contains expected text
    public boolean waitForUrlContains(String urlText) {

        return wait.until(
                ExpectedConditions.urlContains(urlText));
    }

    // Wait until title contains expected text
    public boolean waitForTitleContains(String title) {

        return wait.until(
                ExpectedConditions.titleContains(title));
    }
}