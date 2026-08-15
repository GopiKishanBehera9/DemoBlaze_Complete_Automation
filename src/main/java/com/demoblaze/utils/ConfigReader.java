package com.demoblaze.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {

        try {

            String path = System.getProperty("user.dir")
                    + "/src/main/resources/config.properties";

            FileInputStream fis = new FileInputStream(path);

            properties.load(fis);

            fis.close();

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to load config.properties", e);

        }
    }

    public static String get(String key) {

        String value = properties.getProperty(key);

        if (value == null) {

            throw new RuntimeException(
                    "Property not found: " + key);

        }

        return value;
    }
}