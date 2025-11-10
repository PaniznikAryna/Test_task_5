Feature: Scroll to the top of the page
  Background: The website is open on the main page
    Given Opening the website "https://intershop5.skillbox.ru/"

  Scenario: The user scrolls the page all the way to the bottom and clicks the up button
    When Scroll to the bottom of the page
    And Check the visibility of the up button (#ak-top)
    And Click on the up button
    Then Checking that the page has scrolled to the top