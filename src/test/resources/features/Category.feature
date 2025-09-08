Feature: Category management

  @regression @category
  Scenario: Add a new category
    Given user is logged in
    When user navigates to category section
    And adds a new category with name "Electronics"
    Then category should be added successfully
