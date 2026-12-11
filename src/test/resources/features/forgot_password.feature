
Feature: Xopay Forgot Password

  As a registered Xopay user
  I want to reset my password
  So that I can access my account again

  Scenario: Open Forgot Password screen

    Given the Xopay login screen is displayed
    When I tap the Forgot Password link
    Then I should see the Forgot Password screen

  Scenario: Submit registered mobile number

    Given the Forgot Password screen is displayed
    When I enter my registered mobile number
    And I tap the Continue button
    Then I should see the password reset verification screen
