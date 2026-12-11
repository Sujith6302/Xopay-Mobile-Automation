package com.xopay.pages.authentication;

import com.xopay.constants.AppConstants;
import com.xopay.driver.DriverFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MpinPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    // Locators
    private By securityPinTitle =
            AppiumBy.accessibilityId("Security PIN");

    // Constructor
    public MpinPage() {

        driver = DriverFactory.getDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(AppConstants.EXPLICIT_WAIT)
        );
    }

    // Verify Security PIN Screen
    public boolean isSecurityPinScreenDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            securityPinTitle
                    )
            ).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    // Enter MPIN using numeric keypad
    public void enterMpin(String mpin) {

        if (mpin == null || !mpin.matches("\\d{6}")) {
            throw new IllegalArgumentException(
                    "MPIN must contain exactly 6 digits"
            );
        }

        for (char digit : mpin.toCharArray()) {

            String value = String.valueOf(digit);

            By digitButton =
                    AppiumBy.accessibilityId(value);

            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            digitButton
                    )
            ).click();

            System.out.println("MPIN digit entered");
        }
    }
}