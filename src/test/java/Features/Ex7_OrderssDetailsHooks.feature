Feature: place order feature


  Scenario: fetch currently placed order
    Given user should get logged In
    And user should be at orders Page
    When user click on current Orders
    Then user should see currently placed Order


  Scenario: fetch previously placed order
    Given user should get logged In
    And user should be at orders Page
    When user click on past Orders
    Then user should see previously placed Order


  Scenario: fetch canceled order Info
    Given user should get logged In
    And user should be at orders Page
    When user click on cancel Orders
    Then user should see canceled order Info

