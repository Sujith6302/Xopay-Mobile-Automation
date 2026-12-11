
Feature: Xopay MPIN Verification

  As a Xopay user
  I want to verify my MPIN
  So that I can securely access my dashboard

  Scenario: Verify with valid MPIN

    Given the MPIN screen is displayed
    When I enter a valid MPIN
    And I tap the MPIN Verify button
    Then I should see the Xopay dashboard

  Scenario: Verify with invalid MPIN

    Given the MPIN screen is displayed
    When I enter an invalid MPIN
    And I tap the MPIN Verify button
    Then I should see an MPIN validation error

  Scenario: Verify with empty MPIN

    Given the MPIN screen is displayed
    When I submit without entering an MPIN
    Then I should see an MPIN required message
