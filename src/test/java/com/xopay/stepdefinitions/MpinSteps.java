
package com.xopay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class MpinSteps {

    @Given("the MPIN screen is displayed")
    public void mpinScreenIsDisplayed() {
        System.out.println("MPIN screen displayed");
    }

    @When("I enter a valid MPIN")
    public void enterValidMpin() {
        System.out.println("Enter valid test MPIN");
    }

    @When("I enter an invalid MPIN")
    public void enterInvalidMpin() {
        System.out.println("Enter invalid test MPIN");
    }

    @When("I tap the MPIN Verify button")
    public void tapMpinVerifyButton() {
        System.out.println("Tap MPIN Verify button");
    }

    @Then("I should see the Xopay dashboard")
    public void verifyDashboard() {
        System.out.println("Verify Xopay dashboard");
    }

    @Then("I should see an MPIN validation error")
    public void verifyMpinError() {
        System.out.println("Verify MPIN validation error");
    }

    @When("I submit without entering an MPIN")
    public void submitEmptyMpin() {
        System.out.println("Submit empty MPIN");
    }

    @Then("I should see an MPIN required message")
    public void verifyMpinRequiredMessage() {
        System.out.println("Verify MPIN required message");
    }
}
