
Feature: Xopay App Onboarding

  As a new Xopay user
  I want to complete the onboarding screens
  So that I can access the login screen

  Scenario: Complete first-time onboarding

    Given the Xopay application is launched
    When I complete the onboarding screens
    Then I should see the login screen
