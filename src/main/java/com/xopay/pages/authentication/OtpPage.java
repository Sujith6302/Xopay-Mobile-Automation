package com.xopay.pages.authentication;

import com.xopay.driver.DriverFactory;
import com.xopay.utils.WaitUtils;

import io.appium.java_client.android.AndroidDriver;

public class OtpPage {

    private AndroidDriver driver;
    private WaitUtils waitUtils;

    public OtpPage() {
        driver = DriverFactory.getDriver();
        waitUtils = new WaitUtils(driver);
    }

    // OTP screen locators and methods
    // will be added after inspecting the actual OTP screen.

}
