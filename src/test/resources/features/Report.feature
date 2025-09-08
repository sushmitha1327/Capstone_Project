Feature: Report management

  @regression @report
  Scenario: Generate sales report
    Given user is logged in
    When user navigates to reports section
    Then sales report should be available
