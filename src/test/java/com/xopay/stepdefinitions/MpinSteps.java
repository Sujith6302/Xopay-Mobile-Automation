package com.xopay.stepdefinitions;

import com.xopay.pages.authentication.MpinPage;
import com.xopay.utils.ConfigReader;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.junit.jupiter.api.Assertions;

public class MpinSteps {

    private MpinPage mpinPage;

    private MpinPage getMpinPage() {
        if (mpinPage == null) {
            mpinPage = new MpinPage();
        }
        return mpinPage;
    }

    @Then("the Security PIN screen should be displayed")
    public void verifySecurityPinScreen() {
        Assertions.assertTrue(
                getMpinPage().isSecurityPinScreenDisplayed(),
                "Security PIN screen is not displayed"
        );
    }

    @When("the user enters the valid MPIN")
    public void enterMpin() {
        String mpin = System.getProperty("test.mpin");
        if (mpin == null || mpin.isBlank()) {
            mpin = ConfigReader.getProperty("test.mpin");
        }
        if (mpin == null || mpin.isBlank()) {
            throw new IllegalStateException(
                    "6-digit MPIN is not configured. Pass -Dtest.mpin=<6-digits> or set test.mpin in config.properties"
            );
        }
        getMpinPage().enterMpin(mpin.trim());
    }
}