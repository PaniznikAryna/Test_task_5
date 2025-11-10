Feature: Checking the functionality in the planner
  Background: The main page of the planner is open
    Given Opening the website "https://qa.skillbox.ru/module15/bignotes/#/"

  Scenario: Adding and deleting a record, checking for original records
    When Memorizing the original recordings
    And Adding 10 new records
    And Deleting the top record
    And Scroll down the list of records
    Then Checking for original records