package com.demoblaze.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.demoblaze.utils.AllureEnvironmentUtils;
import com.demoblaze.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    protected WebDriver driver;

    // Getter for TestListener
    public WebDriver getDriver() {
        return driver;
    }

    // ==========================================
    // Allure Environment Configuration
    // ==========================================

    @BeforeSuite(alwaysRun = true)
    public void createAllureEnvironment() {

        AllureEnvironmentUtils.createEnvironmentFile();
    }

    // ==========================================
    // Browser Setup
    // ==========================================

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        String browser =
                ConfigReader.get("browser");

        boolean headless =
                Boolean.parseBoolean(
                        ConfigReader.get("headless"));

        switch (browser.toLowerCase()) {

            case "chrome":

                WebDriverManager.chromedriver().setup();

                ChromeOptions chromeOptions =
                        new ChromeOptions();

                if (headless) {

                    chromeOptions.addArguments(
                            "--headless=new");
                }

                chromeOptions.addArguments(
                        "--start-maximized");

                driver =
                        new ChromeDriver(
                                chromeOptions);

                break;

            case "edge":

                WebDriverManager.edgedriver().setup();

                EdgeOptions edgeOptions =
                        new EdgeOptions();

                if (headless) {

                    edgeOptions.addArguments(
                            "--headless=new");
                }

                driver =
                        new EdgeDriver(
                                edgeOptions);

                break;

            case "firefox":

                WebDriverManager.firefoxdriver().setup();

                FirefoxOptions firefoxOptions =
                        new FirefoxOptions();

                if (headless) {

                    firefoxOptions.addArguments(
                            "--headless");
                }

                driver =
                        new FirefoxDriver(
                                firefoxOptions);

                break;

            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: "
                                + browser);
        }

        // ==========================================
        // Implicit Wait
        // ==========================================

        driver.manage()
                .timeouts()
                .implicitlyWait(
                        Duration.ofSeconds(
                                Long.parseLong(
                                        ConfigReader.get(
                                                "implicit.wait"))));

        // ==========================================
        // Page Load Timeout
        // ==========================================

        driver.manage()
                .timeouts()
                .pageLoadTimeout(
                        Duration.ofSeconds(
                                Long.parseLong(
                                        ConfigReader.get(
                                                "page.load.timeout"))));

        // ==========================================
        // Maximize Browser
        // ==========================================

        driver.manage()
                .window()
                .maximize();

        // ==========================================
        // Launch Application
        // ==========================================

        driver.get(
                ConfigReader.get("base.url"));
    }

    // ==========================================
    // Browser Teardown
    // ==========================================

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            driver = null;
        }
    }
}