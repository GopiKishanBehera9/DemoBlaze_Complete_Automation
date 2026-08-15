package com.demoblaze.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactPage {

    private WebDriver driver;

    private WebDriverWait wait;

    private By email =
            By.id("recipient-email");

    private By name =
            By.id("recipient-name");

    private By message =
            By.id("message-text");

    private By sendButton =
            By.xpath("//button[contains(text(),'Send message')]");

    public ContactPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15));
    }

    public void enterEmail(String value) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(email))
                .sendKeys(value);
    }

    public void enterName(String value) {

        driver.findElement(name)
                .sendKeys(value);
    }

    public void enterMessage(String value) {

        driver.findElement(message)
                .sendKeys(value);
    }

    public void clickSend() {

        wait.until(
                ExpectedConditions.elementToBeClickable(sendButton))
                .click();
    }

    public void sendMessage(
            String emailValue,
            String nameValue,
            String messageValue) {

        enterEmail(emailValue);

        enterName(nameValue);

        enterMessage(messageValue);

        clickSend();
    }
}