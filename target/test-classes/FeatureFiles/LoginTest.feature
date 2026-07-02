Feature: Validate Login Functionality

  Scenario: Validate login funcionality with correct credentials
    Given user opens the browser url of facebook
    And user enters the username
    And user enters the password
    When user clicks on login button of facebook
    Then user lands into the Homepage of the application

  @sanity
  Scenario: Validate login funcionality with correct credentials
    Given user opens the browser url of facebook
    And user enters the username
    And user enters the password
    When user clicks on login button of facebook
    Then user lands into the Homepage of the application

  Scenario Outline: Validate login funcionality with incorrect credentials
    Given user opens the browser url of facebook
    And user enters the username as "<username>"
    And user enters the password as "<password>"
    When user clicks on login button of facebook
    But the entered credentials are wrong
    Then an error message will be displayed on the loginpage

    Examples: 
      | username | password  |
      | test123  | test@1234 |
      | test123  | test@1234 |
      | test123  | test@1234 |
