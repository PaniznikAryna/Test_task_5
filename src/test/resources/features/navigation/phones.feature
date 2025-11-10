Feature: Going to the catalog "ТЕЛЕФОНЫ"
  Background: The website is open on the main page
    Given Opening the website "https://intershop5.skillbox.ru/"

  Scenario: The user goes to the "ТЕЛЕФОНЫ" subdirectory in the navigation menu
    When Hover the mouse cursor over the "Каталог" section
    And Hover the mouse cursor over the "Электроника" section
    And Click on the "Телефоны" subsection
    Then Checking the page "Телефоны" title