package com.xopay.stepdefinitions;

import com.xopay.driver.DriverFactory;
import com.xopay.pages.onboarding.OnboardingPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import org.junit.jupiter.api.Assertions;

public class OnboardingSteps {

    private OnboardingPage onboardingPage;

    private OnboardingPage getOnboardingPage() {
        if (onboardingPage == null) {
            onboardingPage = new OnboardingPage();
        }
        return onboardingPage;
    }

    @Given("the user launches the Xopay application")
    public void launchXopayApplication() {
        Assertions.assertNotNull(
                DriverFactory.getDriver(),
                "Appium driver was not initialized"
        );
    }

    @When("the user clicks the Next button")
    public void clickNextButton() {
        getOnboardingPage().clickNext();
    }

    @When("the user clicks the Get Started button")
    public void clickGetStartedButton() {
        getOnboardingPage().clickGetStarted();
    }
}
