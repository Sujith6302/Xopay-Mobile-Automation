package com.xopay.pages.onboarding;

import com.xopay.driver.DriverFactory;
import com.xopay.utils.WaitUtils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;

public class OnboardingPage {

    private AndroidDriver driver;
    private WaitUtils waitUtils;

    // Onboarding locators
    private By nextButton =
            AppiumBy.accessibilityId("Next");

    private By getStartedButton =
            AppiumBy.accessibilityId("Get Started");

    // Constructor
    public OnboardingPage() {

        driver = DriverFactory.getDriver();
        waitUtils = new WaitUtils(driver);
    }

    // Click Next button
    public void clickNext() {

        waitUtils.click(nextButton);

        System.out.println("Next button clicked");
    }

    // Click Get Started button
    public void clickGetStarted() {

        waitUtils.click(getStartedButton);

        System.out.println("Get Started button clicked");
    }
}
