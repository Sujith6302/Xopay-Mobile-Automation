package com.xopay.pages.home;

import com.xopay.constants.AppConstants;
import com.xopay.driver.DriverFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    // Locators
    private By homeNavItem =
            AppiumBy.accessibilityId("Home");

    private By walletItem =
            AppiumBy.accessibilityId("Wallet");

    // Constructor
    public HomePage() {
        driver = DriverFactory.getDriver();
        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(AppConstants.EXPLICIT_WAIT)
        );
    }

    // Verify Home Screen
    public boolean isHomeScreenDisplayed() {
        try {
            boolean homeVisible = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(homeNavItem)
            ).isDisplayed();
            boolean walletVisible = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(walletItem)
            ).isDisplayed();
            return homeVisible && walletVisible;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
