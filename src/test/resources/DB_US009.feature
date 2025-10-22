@us9
Feature: Retrieve meetings with total payments above 100

  Scenario: Get all meetings where total paid amount is over 100
    Given US9 the reserve_meetings table is available
    When US9 I query for meetings with total paid amount greater than 100
    Then US9 I should get 5 meetings