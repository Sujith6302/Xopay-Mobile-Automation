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

    private By signInElements =
            By.xpath("//*[@content-desc='Sign In']");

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

    // Wait until both input fields are available
    private List<WebElement> getInputFields() {

        return wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(
                        inputFields, 1
                )
        );
    }

    private void typeIntoFlutterField(int index, String value) {
        WebElement field = getInputFields().get(index);
        wait.until(ExpectedConditions.elementToBeClickable(field)).click();

        // Re-fetch by className after focus in case Flutter rebuilds semantics or changes hint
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

        List<WebElement> buttons = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(
                        signInElements, 1
                )
        );

        WebElement signInButton =
                buttons.get(buttons.size() - 1);

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        signInButton
                )
        ).click();

        System.out.println("Sign In button clicked");
    }

    // Click Forgot Password
    public void clickForgotPassword() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        forgotPassword
                )
        ).click();
    }

    // Click Create Account
    public void clickCreateAccount() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        createAccount
                )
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
}