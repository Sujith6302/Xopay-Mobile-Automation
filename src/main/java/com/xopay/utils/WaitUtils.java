
package com.xopay.utils;

import com.xopay.constants.AppConstants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private WebDriverWait wait;

    // Constructor
    public WaitUtils(WebDriver driver) {

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(AppConstants.EXPLICIT_WAIT)
        );
    }

    // Wait until element is visible
    public WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Wait until element is clickable
    public WebElement waitForClickable(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // Click element after waiting
    public void click(By locator) {

        waitForClickable(locator).click();
    }

    // Enter text after waiting
    public void enterText(By locator, String text) {

        WebElement element = waitForVisibility(locator);

        element.clear();
        element.sendKeys(text);
    }
}
