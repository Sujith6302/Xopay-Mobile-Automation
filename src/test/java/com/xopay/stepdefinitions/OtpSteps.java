package com.xopay.stepdefinitions;

import com.xopay.pages.authentication.OtpPage;
import com.xopay.utils.ConfigReader;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.jupiter.api.Assertions;

public class OtpSteps {

    private OtpPage otpPage;

    private OtpPage getOtpPage() {
        if (otpPage == null) {
            otpPage = new OtpPage();
        }
        return otpPage;
    }

    @Then("the OTP screen should be displayed")
    public void verifyOtpScreen() {
        Assertions.assertTrue(
                getOtpPage().isOtpScreenDisplayed(),
                "OTP screen is not displayed"
        );
    }

    @When("the user enters the valid OTP")
    public void enterOTP() {

        String otp = System.getProperty("test.otp");

        if (otp == null || otp.isBlank()) {
            otp = ConfigReader.getProperty("test.otp");
        }

        if (otp == null || otp.isBlank()) {
            throw new IllegalStateException(
                    "OTP is not configured"
            );
        }

        getOtpPage().enterOTP(otp.trim());
    }

    @When("the user clicks the OTP Verify button")
    public void clickOTPVerify() {
        getOtpPage().clickConfirm();
    }
}