package com.demoblaze.utils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.qameta.allure.Allure;

public class ScreenshotUtils {

    private ScreenshotUtils() {
        // Utility class
    }

    public static void attachScreenshotToAllure(
            WebDriver driver,
            String testName) {

        try {

            // ==========================================
            // 1. Create screenshots/failed directory
            // ==========================================

            String screenshotDirectory =
                    System.getProperty("user.dir")
                    + File.separator
                    + "screenshots"
                    + File.separator
                    + "failed";

            Path screenshotPath =
                    Paths.get(screenshotDirectory);

            Files.createDirectories(screenshotPath);

            // ==========================================
            // 2. Take screenshot as bytes
            // ==========================================

            byte[] screenshot =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);

            // ==========================================
            // 3. Save screenshot to physical folder
            // ==========================================

            String fileName =
                    testName + ".png";

            Path filePath =
                    screenshotPath.resolve(fileName);

            Files.write(
                    filePath,
                    screenshot);

            System.out.println(
                    "Screenshot saved: "
                    + filePath.toAbsolutePath());

            // ==========================================
            // 4. Attach screenshot to Allure
            // ==========================================

            Allure.addAttachment(
                    "Failed Test Screenshot - "
                    + testName,
                    "image/png",
                    new ByteArrayInputStream(
                            screenshot),
                    ".png");

            System.out.println(
                    "Screenshot attached to Allure: "
                    + testName);

        } catch (IOException e) {

            System.out.println(
                    "Unable to save screenshot: "
                    + e.getMessage());

        } catch (Exception e) {

            System.out.println(
                    "Unable to attach screenshot to Allure: "
                    + e.getMessage());
        }
    }
}