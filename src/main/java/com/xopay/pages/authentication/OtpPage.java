package com.xopay.pages.authentication;

import com.xopay.constants.AppConstants;
import com.xopay.driver.DriverFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OtpPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    // Locators
    private By otpTitle =
            AppiumBy.accessibilityId("OTP Verification");

    private By otpInput =
            By.className("android.widget.EditText");

    private By confirmButton =
            AppiumBy.accessibilityId("Confirm");

    // Constructor
    public OtpPage() {

        driver = DriverFactory.getDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(AppConstants.EXPLICIT_WAIT)
        );
    }

    // Enter OTP
    public void enterOTP(String otp) {

        WebElement field = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        otpInput
                )
        );

        field.clear();
        field.sendKeys(otp);

        System.out.println("OTP entered");
    }

    // Click Confirm
    public void clickConfirm() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        confirmButton
                )
        ).click();

        System.out.println("OTP Confirm button clicked");
    }

    // Verify OTP Screen
    public boolean isOtpScreenDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            otpTitle
                    )
            ).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}