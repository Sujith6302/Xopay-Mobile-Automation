
Feature: Xopay OTP Verification

  As a Xopay user
  I want to verify my OTP
  So that I can continue authentication

  Scenario: Verify with valid OTP

    Given the OTP verification screen is displayed
    When I enter a valid OTP
    And I tap the OTP Verify button
    Then I should see the MPIN screen

  Scenario: Verify with invalid OTP

    Given the OTP verification screen is displayed
    When I enter an invalid OTP
    And I tap the OTP Verify button
    Then I should see an OTP validation error

  Scenario: Verify with empty OTP

    Given the OTP verification screen is displayed
    When I submit the OTP without entering any digits
    Then I should see an OTP required message
