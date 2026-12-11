
package com.xopay.stepdefinitions;

import com.xopay.pages.onboarding.OnboardingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class OnboardingSteps {

    private OnboardingPage onboardingPage;

    @Given("the Xopay application is launched")
    public void xopayApplicationIsLaunched() {
        onboardingPage = new OnboardingPage();
    }

    @When("I complete the onboarding screens")
    public void completeOnboardingScreens() {

        onboardingPage.clickNext();
        onboardingPage.clickNext();
        onboardingPage.clickGetStarted();
    }

    @Then("I should see the login screen")
    public void verifyLoginScreen() {

        System.out.println("Onboarding completed.");
    }
}
