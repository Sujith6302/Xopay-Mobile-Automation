
Feature: Xopay New User Registration

  As a new Xopay user
  I want to create an account
  So that I can use Xopay services

  Scenario: Open registration screen

    Given the Xopay login screen is displayed
    When I tap the Create Account link
    Then I should see the registration screen

  Scenario: Register with valid details

    Given the registration screen is displayed
    When I enter valid registration details
    And I submit the registration form
    Then I should see the OTP verification screen

  Scenario: Register with incomplete details

    Given the registration screen is displayed
    When I submit the registration form without required details
    Then I should see the required field validation messages
