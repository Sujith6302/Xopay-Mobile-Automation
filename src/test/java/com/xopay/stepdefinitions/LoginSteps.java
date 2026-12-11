package com.xopay.stepdefinitions;

import com.xopay.pages.authentication.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private LoginPage loginPage;

    private LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    @Given("the user is on the Sign In screen")
    @Then("the Sign In screen should be displayed")
    public void verifySignInScreenDisplayed() {
        Assertions.assertTrue(
                getLoginPage().isLoginScreenDisplayed(),
                "Sign In screen is not displayed"
        );
    }

    @When("the user enters the registered mobile number")
    public void enterMobileNumber() {
        getLoginPage().enterMobileNumber("9677362034");
    }

    @When("the user enters the valid password")
    public void enterPassword() {
        getLoginPage().enterPassword("Password");
    }

    @When("the user clicks the Sign In button")
    public void clickSignIn() {
        getLoginPage().clickSignIn();
    }

    @When("the user enters the invalid mobile number")
    public void theUserEntersInvalidMobileNumber() {
        getLoginPage().enterInvalidMobileNumber();
    }

    @When("the user enters the invalid password")
    public void theUserEntersInvalidPassword() {
        getLoginPage().enterInvalidPassword();
    }

    @Then("the invalid credentials error message should be displayed")
    public void theInvalidCredentialsErrorMessageShouldBeDisplayed() {
        Assertions.assertTrue(
                getLoginPage().isInvalidCredentialsMessageDisplayed(),
                "Invalid credentials error message was not displayed"
        );
    }

    @When("the user clicks the Forgot Password link")
    public void clickForgotPasswordLink() {
        getLoginPage().clickForgotPassword();
    }

    @Then("the Forgot Password screen should be displayed")
    public void verifyForgotPasswordScreenDisplayed() {
        Assertions.assertTrue(
                getLoginPage().isForgotPasswordScreenDisplayed(),
                "Forgot Password screen is not displayed"
        );
    }
}
