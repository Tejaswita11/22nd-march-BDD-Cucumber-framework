Feature: login to app with Test data


  Scenario: login to app with valid Test Data
    Given user click on login button
    When user enter UN as "abc"
    And user enter PWD as "xyz"
    And user click on login button
    Then home should be visible with logo text "Swag Labs"
