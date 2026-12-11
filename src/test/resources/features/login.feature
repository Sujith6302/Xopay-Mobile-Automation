
Feature: Xopay Existing User Login

  Scenario: Successful login with valid credentials and OTP

    Given the user launches the Xopay application
    When the user clicks the Next button
    And the user clicks the Get Started button
    Then the Sign In screen should be displayed

    When the user enters the registered mobile number
    And the user enters the valid password
    And the user clicks the Sign In button
    Then the OTP screen should be displayed

    When the user enters the valid OTP
    And the user clicks the OTP Verify button
    Then the Security PIN screen should be displayed
    When the user enters the valid MPIN
    Then the Home screen should be displayed



#   Scenario: Successful login with valid credentials and OTP
#
#     Given the user launches the Xopay application
#     When the user clicks the Next button
#     And the user clicks the Get Started button
#     Then the Sign In screen should be displayed
#
#     When the user enters the registered mobile number
#     And the user enters the valid password
#     And the user clicks the Sign In button
#     Then the OTP screen should be displayed
#
#     When the user enters the valid OTP
#     And the user clicks the OTP Verify button
#     Then the Home screen should be displayed
#
#
#   Scenario: Login with valid credentials
#
#     Given the Xopay login screen is displayed
#     When I enter a valid mobile number
#     And I enter a valid password
#     And I tap the Sign In button
#     Then I should see the OTP screen
#
#   Scenario: Login with invalid mobile number
#
#     Given the Xopay login screen is displayed
#     When I enter an invalid mobile number
#     And I enter a valid password
#     And I tap the Sign In button
#     Then I should see an appropriate login error
#
#   Scenario: Login with invalid password
#
#     Given the Xopay login screen is displayed
#     When I enter a valid mobile number
#     And I enter an invalid password
#     And I tap the Sign In button
#     Then I should see an appropriate login error
