package com.xopay.pages.authentication;

import com.xopay.driver.DriverFactory;
import com.xopay.utils.WaitUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;

public class ForgotPasswordPage {

    private AndroidDriver driver;
    private WaitUtils waitUtils;

    // Locators
    private By mobileNumberField =
            By.className("android.widget.EditText");

    private By continueButton =
            AppiumBy.accessibilityId("Continue");

    private By backButton =
            AppiumBy.accessibilityId("Back");

    // Constructor
    public ForgotPasswordPage() {
        driver = DriverFactory.getDriver();
        waitUtils = new WaitUtils(driver);
    }

    // Enter registered mobile number
    public void enterMobileNumber(String mobileNumber) {
        waitUtils.enterText(mobileNumberField, mobileNumber);
    }

    // Click Continue button
    public void clickContinue() {
        waitUtils.click(continueButton);
    }

    // Click Back button
    public void clickBack() {
        waitUtils.click(backButton);
    }

    // Check whether mobile number field is displayed
    public boolean isMobileNumberFieldDisplayed() {
        return driver.findElement(mobileNumberField).isDisplayed();
    }
}
