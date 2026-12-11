
package com.xopay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class RegisterSteps {

    @Given("the registration screen is displayed")
    public void registrationScreenIsDisplayed() {
        System.out.println("Registration screen displayed");
    }

    @When("I tap the Create Account link")
    public void tapCreateAccountLink() {
        System.out.println("Tap Create Account link");
    }

    @Then("I should see the registration screen")
    public void verifyRegistrationScreen() {
        System.out.println("Verify registration screen");
    }

    @When("I enter valid registration details")
    public void enterValidRegistrationDetails() {
        System.out.println("Enter valid registration details");
    }

    @When("I submit the registration form")
    public void submitRegistrationForm() {
        System.out.println("Submit registration form");
    }

    @Then("I should see the OTP verification screen")
    public void verifyOtpScreen() {
        System.out.println("Verify OTP screen");
    }

    @When("I submit the registration form without required details")
    public void submitEmptyRegistrationForm() {
        System.out.println("Submit empty registration form");
    }

    @Then("I should see the required field validation messages")
    public void verifyRequiredFieldMessages() {
        System.out.println("Verify required field messages");
    }
}
