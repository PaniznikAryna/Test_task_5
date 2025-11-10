Feature: Going to the catalog "ПЛАНШЕТЫ"
  Background: The website is open on the main page
    Given Opening the website "https://intershop5.skillbox.ru/"

  Scenario: The user goes to the "ПЛАНШЕТЫ" subdirectory in the navigation menu
    When Hover the mouse cursor over the "Каталог" section
    And Hover the mouse cursor over the "Электроника" section
    And Click on the "Планшеты" subsection
    Then Checking the page "Планшеты" title