@run2
Feature: Validate quizzes with pass_mark 100 and their associated questions

  Scenario: Verify quiz IDs with pass_mark 100 and their linked questions
    Given The database connection is established
    When I execute the query to join quizzes and quizzes_questions tables
    And I filter quizzes where pass_mark equals 100
    Then I should see the list of quiz IDs with pass_mark 100
    And I should verify that each quiz ID has associated questions