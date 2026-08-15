package com.demoblaze.utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class AllureEnvironmentUtils {

    private AllureEnvironmentUtils() {
        // Utility class
    }

    public static void createEnvironmentFile() {

        try {

            String allureResultsPath =
                    System.getProperty("user.dir")
                    + File.separator
                    + "allure-results";

            File allureResultsDirectory =
                    new File(allureResultsPath);

            if (!allureResultsDirectory.exists()) {
                allureResultsDirectory.mkdirs();
            }

            File environmentFile =
                    new File(
                        allureResultsDirectory,
                        "environment.properties");

            FileWriter writer =
                    new FileWriter(environmentFile);

            writer.write(
                    "Tester="
                    + ConfigReader.get("tester.name")
                    + System.lineSeparator());

            writer.write(
                    "Environment="
                    + ConfigReader.get("environment")
                    + System.lineSeparator());

            writer.write(
                    "Application="
                    + ConfigReader.get("application.name")
                    + System.lineSeparator());

            writer.write(
                    "Version="
                    + ConfigReader.get("application.version")
                    + System.lineSeparator());

            writer.write(
                    "Browser="
                    + ConfigReader.get("browser")
                    + System.lineSeparator());

            writer.write(
                    "Framework=Selenium + Java + TestNG"
                    + System.lineSeparator());

            writer.write(
                    "Java Version="
                    + System.getProperty("java.version")
                    + System.lineSeparator());

            writer.write(
                    "Operating System="
                    + System.getProperty("os.name")
                    + System.lineSeparator());

            writer.close();

            System.out.println(
                    "Allure environment.properties created successfully.");

        } catch (IOException e) {

            System.out.println(
                    "Unable to create Allure environment file: "
                    + e.getMessage());
        }
    }
}