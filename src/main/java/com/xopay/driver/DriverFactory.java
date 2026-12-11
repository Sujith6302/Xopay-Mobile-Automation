
package com.xopay.driver;

import com.xopay.utils.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.URI;
import java.time.Duration;

public class DriverFactory {

    private static AndroidDriver driver;

    // Start Appium driver
    public static AndroidDriver startDriver() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        // Read device configuration
        options.setPlatformName(
                ConfigReader.getProperty("platform.name")
        );

        options.setAutomationName(
                ConfigReader.getProperty("automation.name")
        );

        options.setDeviceName(
                ConfigReader.getProperty("device.name")
        );

        options.setUdid(
                ConfigReader.getProperty("device.udid")
        );

        // Read Xopay application configuration
        options.setAppPackage(
                ConfigReader.getProperty("app.package")
        );

        options.setAppActivity(
                ConfigReader.getProperty("app.activity")
        );

        // Read Appium settings
        options.setNoReset(
                Boolean.parseBoolean(
                        ConfigReader.getProperty("app.noReset")
                )
        );

        options.setAutoGrantPermissions(true);

        options.setNewCommandTimeout(
                Duration.ofSeconds(
                        Long.parseLong(
                                ConfigReader.getProperty("app.newCommandTimeout")
                        )
                )
        );

        // Connect to Appium server
        driver = new AndroidDriver(
                URI.create(ConfigReader.getProperty("appium.server.url")).toURL(),
                options
        );

        System.out.println("Appium Driver Started Successfully!");

        return driver;
    }

    // Get existing driver
    public static AndroidDriver getDriver() {
        return driver;
    }

    // Stop Appium driver
    public static void stopDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;

            System.out.println("Appium Driver Stopped!");
        }
    }
}
