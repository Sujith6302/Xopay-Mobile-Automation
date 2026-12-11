package com.xopay.stepdefinitions;

import com.xopay.pages.home.HomePage;

import io.cucumber.java.en.Then;

import org.junit.jupiter.api.Assertions;

public class HomeSteps {

    private HomePage homePage;

    private HomePage getHomePage() {
        if (homePage == null) {
            homePage = new HomePage();
        }
        return homePage;
    }

    @Then("the Home screen should be displayed")
    public void verifyHomeScreenDisplayed() {
        Assertions.assertTrue(
                getHomePage().isHomeScreenDisplayed(),
                "Home screen is not displayed"
        );
    }
}
