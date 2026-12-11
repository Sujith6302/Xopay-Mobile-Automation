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
}