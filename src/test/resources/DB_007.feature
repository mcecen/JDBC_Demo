@us7
Feature: Verify Webinar ID by Start Date
  As a tester
  I want to verify that the webinar with a specific start date has the correct ID
  So that I can ensure data accuracy in the webinars table

  Scenario: Verify webinar ID for a given start date
    Given I connect to the MySQL database
    When I query the webinars table for start_date 1727814600
    Then The webinar ID should be 1998

