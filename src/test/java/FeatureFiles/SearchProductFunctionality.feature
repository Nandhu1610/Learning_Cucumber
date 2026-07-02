Feature: Validate search product functionality

  Scenario Outline: Test search product
    Given user opens the browser url of amazon
    And user enters the username for amazon as "<username>"
    And user enters the password for amazon as "<password>"
    When user clicks on login button of amazon
    Then user will be navigated to amazon homepage
    And user enters product as "<products>" in search box
    And user hits enter button
    Then all list of "<product>" will be displayed

    Examples: 
      | username | password  | product |
      | test123  | test@1234 | shoes   |
