
package com.xopay.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    // Load configuration file
    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config/config.properties")) {

            properties = new Properties();

            if (input == null) {
                throw new RuntimeException(
                        "config.properties file not found!"
                );
            }

            properties.load(input);

            System.out.println("Configuration loaded successfully!");

        } catch (Exception e) {
            throw new RuntimeException(
                    "Unable to load configuration", e
            );
        }
    }

    // Read configuration value
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
