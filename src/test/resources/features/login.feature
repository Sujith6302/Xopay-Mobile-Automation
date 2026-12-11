
Feature: Xopay User Login

  Background:
    Given the user launches the Xopay application
    When the user clicks the Next button
    And the user clicks the Get Started button
    Then the Sign In screen should be displayed

  @validLogin
  Scenario: Successful login with valid credentials

    When the user enters the registered mobile number
    And the user enters the valid password
    And the user clicks the Sign In button
    Then the OTP screen should be displayed

    When the user enters the valid OTP
    And the user clicks the OTP Verify button
    Then the Security PIN screen should be displayed

    When the user enters the valid MPIN
    Then the Home screen should be displayed

  @invalidLogin
  Scenario: Login with invalid credentials

    When the user enters the invalid mobile number
    And the user enters the invalid password
    And the user clicks the Sign In button
    Then the invalid credentials error message should be displayed


  @forgotPassword
  Scenario: Verify Forgot Password navigation

    When the user clicks the Forgot Password link
    Then the Forgot Password screen should be displayed

