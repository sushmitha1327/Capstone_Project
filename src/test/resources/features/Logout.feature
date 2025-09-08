Feature: Logout functionality

  @smoke @logout
  Scenario: Logout from dashboard
    Given user is logged in
    When user clicks on logout button
    Then user should be redirected to login page
