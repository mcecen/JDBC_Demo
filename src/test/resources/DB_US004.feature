@run1
Feature: In the quizzes table,
  write the query that shows the limited questions
  and the number of questions and verify its id.

    Scenario: Verify the id of the limited number of questions in the quizzes table
        Given The database connection is established
        When I execute the query to select a limited number of questions from the quizzes table
        Then I should see the questions with their corresponding ids
        And I should verify that the ids are correct for the limited questions displayed