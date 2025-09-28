Feature: Login functionality

  Scenario: Valid login
    Given I launch the browser
    When I open the login page
    And I enter username "admin" and password "password123"
    And I click the login button
    Then I should be navigated to the home page
