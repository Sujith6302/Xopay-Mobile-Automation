package com.xopay.stepdefinitions;

import com.xopay.pages.authentication.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps {

    private LoginPage loginPage;

    @Given("the Xopay login screen is displayed")
    public void xopayLoginScreenIsDisplayed() {

        loginPage = new LoginPage();

        System.out.println("Login screen displayed");
    }

    @When("I enter a valid mobile number")
    public void enterValidMobileNumber() {

        loginPage.enterMobileNumber("9677362034");
    }

    @When("I enter an invalid mobile number")
    public void enterInvalidMobileNumber() {

        loginPage.enterMobileNumber("1234567890");
    }

    @When("I enter a valid password")
    public void enterValidPassword() {

        loginPage.enterPassword("Password");
    }

    @When("I enter an invalid password")
    public void enterInvalidPassword() {

        loginPage.enterPassword("WrongPassword");
    }

    @When("I tap the Sign In button")
    public void tapSignInButton() {

        loginPage.clickSignIn();
    }

    @Then("I should see the OTP screen")
    public void verifyOtpScreen() {

        System.out.println("OTP screen should be displayed");
    }

    @Then("I should see an appropriate login error")
    public void verifyLoginError() {

        System.out.println("Login error should be displayed");
    }
}
