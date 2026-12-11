package com.xopay.pages.authentication;

import com.xopay.driver.DriverFactory;
import com.xopay.utils.WaitUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage {

    private AndroidDriver driver;
    private WaitUtils waitUtils;

    // Locators
    private By inputFields =
            By.className("android.widget.EditText");

    private By forgotPassword =
            AppiumBy.accessibilityId("Forgot Password ?");

    private By createAccount =
            AppiumBy.accessibilityId("Create Account ?");

    private By signInButtons =
            AppiumBy.accessibilityId("Sign In");

    // Constructor
    public LoginPage() {
        driver = DriverFactory.getDriver();
        waitUtils = new WaitUtils(driver);
    }

    // Enter Mobile Number
    public void enterMobileNumber(String mobileNumber) {

        List<WebElement> fields =
                driver.findElements(inputFields);

        fields.get(0).clear();
        fields.get(0).sendKeys(mobileNumber);
    }

    // Enter Password
    public void enterPassword(String password) {

        List<WebElement> fields =
                driver.findElements(inputFields);

        fields.get(1).clear();
        fields.get(1).sendKeys(password);
    }

    // Click Sign In
    public void clickSignIn() {

        List<WebElement> buttons =
                driver.findElements(signInButtons);

        buttons.get(buttons.size() - 1).click();
    }

    // Click Forgot Password
    public void clickForgotPassword() {
        waitUtils.click(forgotPassword);
    }

    // Click Create Account
    public void clickCreateAccount() {
        waitUtils.click(createAccount);
    }

    // Verify Login Screen
    public boolean isLoginScreenDisplayed() {
        return driver.findElement(signInButtons).isDisplayed();
    }
}
