@us8
Feature: Verify users with financial and installment approval
  I want to verify that users who have both approvals are correctly fetched from the database
  So that I can ensure data consistency in the users table

  Scenario: Verify users with financial and installment approval
    Given US8 I connect to the database
    When US8 I query users with both financial and installment approval
    Then US8 I should get at least one approved user