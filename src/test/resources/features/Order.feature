Feature: Order management

  @regression @order
  Scenario: View order details
    Given user is logged in
    When user navigates to orders section
    Then order list should be displayed
