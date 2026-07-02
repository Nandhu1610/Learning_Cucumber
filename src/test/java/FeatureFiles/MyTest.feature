Feature: Validate Login Functionality

  Scenario: Validate login funcionality with correct credentials
    Given user opens the browser url of facebook
    And user enters the username
    And user enters the password
    When user clicks on login button of facebook
    Then user lands into the Homepage of the application

  Scenario: Validate login funcionality with incorrect credentials
    Given user opens the browser url of facebook
    And user enters the username
    And user enters the password
    When user clicks on login button of facebook
    But the entered credentials are wrong
    Then an error message will be displayed on the loginpage
