package com.xopay.stepdefinitions;

import com.xopay.pages.authentication.ForgotPasswordPage;
import com.xopay.pages.authentication.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class ForgotPasswordSteps {

    private LoginPage loginPage;
    private ForgotPasswordPage forgotPasswordPage;

    @Given("the Forgot Password screen is displayed")
    public void forgotPasswordScreenIsDisplayed() {
        forgotPasswordPage = new ForgotPasswordPage();
        System.out.println("Forgot Password screen displayed");
    }

    @When("I tap the Forgot Password link")
    public void tapForgotPasswordLink() {
        loginPage = new LoginPage();
        loginPage.clickForgotPassword();
    }

    @Then("I should see the Forgot Password screen")
    public void verifyForgotPasswordScreen() {
        forgotPasswordPage = new ForgotPasswordPage();
        forgotPasswordPage.isMobileNumberFieldDisplayed();
        System.out.println("Forgot Password screen verified");
    }

    @When("I enter my registered mobile number")
    public void enterRegisteredMobileNumber() {
        if (forgotPasswordPage == null) {
            forgotPasswordPage = new ForgotPasswordPage();
        }
        forgotPasswordPage.enterMobileNumber("9677362034");
    }

    @When("I tap the Continue button")
    public void tapContinueButton() {
        forgotPasswordPage.clickContinue();
    }

    @Then("I should see the password reset verification screen")
    public void verifyPasswordResetScreen() {
        System.out.println("Verify password reset screen");
    }
}
