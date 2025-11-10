Feature: Going to the catalog "ЧАСЫ"
  Background: The website is open on the main page
    Given Opening the website "https://intershop5.skillbox.ru/"

  Scenario: The user goes to the "ЧАСЫ" subdirectory in the navigation menu
    When Hover the mouse cursor over the "Каталог" section
    And Hover the mouse cursor over the "Электроника" section
    And Click on the "Часы" subsection
    Then Checking the page "Часы" title