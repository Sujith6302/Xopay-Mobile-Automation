
package com.xopay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class OtpSteps {

    @Given("the OTP verification screen is displayed")
    public void otpScreenIsDisplayed() {
        System.out.println("OTP screen displayed");
    }

    @When("I enter a valid OTP")
    public void enterValidOtp() {
        System.out.println("Enter valid test OTP");
    }

    @When("I enter an invalid OTP")
    public void enterInvalidOtp() {
        System.out.println("Enter invalid test OTP");
    }

    @When("I tap the OTP Verify button")
    public void tapOtpVerifyButton() {
        System.out.println("Tap OTP Verify button");
    }

    @Then("I should see the MPIN screen")
    public void verifyMpinScreen() {
        System.out.println("Verify MPIN screen");
    }

    @Then("I should see an OTP validation error")
    public void verifyOtpError() {
        System.out.println("Verify OTP validation error");
    }

    @When("I submit the OTP without entering any digits")
    public void submitEmptyOtp() {
        System.out.println("Submit empty OTP");
    }

    @Then("I should see an OTP required message")
    public void verifyOtpRequiredMessage() {
        System.out.println("Verify OTP required message");
    }
}
