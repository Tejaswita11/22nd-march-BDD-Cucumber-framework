Feature: login to application


  Scenario: login to app with valid data
    Given user is on login page
    When user enter UN
    And user enter PWD
    And user click on login button
    Then the user is redirected to the home page




  Scenario: verify title of an application
    Given user is on login page
    Then title of page should be visible


