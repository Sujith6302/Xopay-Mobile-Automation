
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
import java.util.List;

public class LoginPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    // Locators
    private By inputFields =
            By.className("android.widget.EditText");

    private By signInButton =
            By.xpath("//*[@content-desc='Sign In' and @clickable='true']");

    private By forgotPassword =
            AppiumBy.accessibilityId("Forgot Password ?");

    private By createAccount =
            AppiumBy.accessibilityId("Create Account ?");

    // Constructor
    public LoginPage() {
        driver = DriverFactory.getDriver();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(AppConstants.EXPLICIT_WAIT)
        );
    }

    // Get input fields
    private List<WebElement> getInputFields() {
        return wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(
                        inputFields, 1
                )
        );
    }

    // Enter text into Flutter field
    private void typeIntoFlutterField(int index, String value) {

        WebElement field = getInputFields().get(index);

        wait.until(
                ExpectedConditions.elementToBeClickable(field)
        ).click();

        field = getInputFields().get(index);

        String existingText = field.getText();

        if (existingText != null && !existingText.isEmpty()) {
            field.clear();
            field = getInputFields().get(index);
        }

        field.sendKeys(value);
    }

    // Enter Mobile Number
    public void enterMobileNumber(String mobileNumber) {
        typeIntoFlutterField(0, mobileNumber);
        System.out.println("Mobile number entered");
    }

    // Enter Password
    public void enterPassword(String password) {

        typeIntoFlutterField(1, password);

        try {
            driver.hideKeyboard();
        } catch (Exception ignored) {
            // Keyboard may already be hidden
        }

        System.out.println("Password entered");
    }

    // Click Sign In button
    public void clickSignIn() {
        wait.until(
                ExpectedConditions.elementToBeClickable(signInButton)
        ).click();

        System.out.println("Sign In button clicked");
    }

    // Click Create Account
    public void clickCreateAccount() {

        wait.until(
                ExpectedConditions.elementToBeClickable(createAccount)
        ).click();
    }

    // Verify Login Screen
    public boolean isLoginScreenDisplayed() {
        try {
            return getInputFields().size() >= 2;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // Enter Invalid Mobile Number
    public void enterInvalidMobileNumber() {
        enterMobileNumber("9876543210");
    }

    // Enter Invalid Password
    public void enterInvalidPassword() {
        enterPassword("WrongPassword123");
    }

    // Verify Invalid Credentials Error
    public boolean isInvalidCredentialsMessageDisplayed() {

        try {
            By errorMessage = By.xpath(
                    "//*[contains(@text,'Invalid') or " +
                            "contains(@content-desc,'Invalid')]"
            );

            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            errorMessage
                    )
            ).isDisplayed();

        } catch (TimeoutException e) {
            return false;
        }
    }

    // Click Forgot Password
    public void clickForgotPassword() {

        wait.until(
                ExpectedConditions.elementToBeClickable(forgotPassword)
        ).click();

        System.out.println("Forgot Password clicked");
    }

    // Debug current screen
    public void printCurrentScreenSource() {

        System.out.println("===== CURRENT SCREEN XML =====");
        System.out.println(driver.getPageSource());
    }

    // Verify Forgot Password Screen
    public boolean isForgotPasswordScreenDisplayed() {
        try {
            boolean titleVisible = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.accessibilityId("Change Password")
                    )
            ).isDisplayed();
            boolean sendOtpVisible = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            AppiumBy.accessibilityId("Send OTP")
                    )
            ).isDisplayed();
            return titleVisible && sendOtpVisible;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
