@run3
Feature: Insert and verify support records

  Scenario: Add two support entries with valid user, webinar, and department IDs
    Given The database connection is established
    When I insert two support records with valid user, webinar, and department IDs
    Then I should verify that both support records were inserted successfully
