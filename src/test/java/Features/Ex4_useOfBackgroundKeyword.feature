Feature: background keyword functionality


  Background:
    Given user is on login page
    When user enter UN
    And user enter PWD
    And user click on login button


  Scenario: TC1 login and validate home page logo
    Then the user is redirected to the home page


  Scenario: TC2 login and validate home title page
    Then title of the home page is validated


  Scenario: TC3 verify logout functionality
    Then the user is redirected to the home page
    And click on logout button
    And verify user is logged out from app


