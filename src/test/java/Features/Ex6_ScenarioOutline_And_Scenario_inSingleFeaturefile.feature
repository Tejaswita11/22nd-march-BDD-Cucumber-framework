Feature: Scenario outline & normal scenario in same feature file


  Scenario Outline: create multiple user
    Given user in at signup page
    When user enters "<name>" inside form
    And user enters age as <Age>
    And user confirm gender as "<gender>"
    Then user gets created

    Examples:
      | name | Age | gender |
      | Ram | 21 |  male |
      | Ramesh | 22 |  male |
      | Tejaswita| 25 |  female |
      | Ashish| 22 |  male |

  Scenario: login to app with valid Test Data
    Given user click on login button
    When user enter UN as "abc"
    And user enter PWD as "xyz"
    And user click on login button
    Then home should be visible with logo text "Swag Labs"



