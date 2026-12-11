package com.xopay.pages.authentication;

import com.xopay.driver.DriverFactory;
import com.xopay.utils.WaitUtils;

import io.appium.java_client.android.AndroidDriver;

public class RegisterPage {

    private AndroidDriver driver;
    private WaitUtils waitUtils;

    public RegisterPage() {
        driver = DriverFactory.getDriver();
        waitUtils = new WaitUtils(driver);
    }

    // Registration screen locators and methods
    // will be added after inspecting the actual screen.

}
