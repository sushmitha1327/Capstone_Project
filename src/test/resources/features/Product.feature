Feature: Product management

  @regression @product
  Scenario: Add a new product
    Given user is logged in
    When user navigates to product section
    And adds a new product with name "Test Product"
    Then product should be added successfully
