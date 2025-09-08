Feature: Customer management functionalities in nopCommerce admin

  Scenario: User views Dashboard
    Then User can view Dashboard

  Scenario: User adds a new customer
    When User clicks on Customers menu
    And Click on Customers Menu item
    And Click on Add New button
    Then User can view Add A new Customer page
    When User enter Customer info
    And Click on Save button
    Then User can view confirmation message "The new customer has been added successfully."

  Scenario: User searches customer by Email
    When User clicks on Customers menu
    And Click on Customers Menu item
    And Enter Customer Email in search section
    And Click on search button
    Then User should found desired Email in search result table

  Scenario: User searches customer by Name
    When User clicks on Customers menu
    And Click on Customers Menu item
    And Enter Customer First Name in search section
    And Enter Customer Last Name in search section
    And Click on search button
    Then User should found desired Name in search result table
