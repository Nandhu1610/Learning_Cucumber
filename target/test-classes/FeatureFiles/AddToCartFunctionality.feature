Feature: Validate Add to Cart
Background:
Given user opens the browser url of facebook
    And user enters the username
    And user enters the password
    When user clicks on login button of facebook
    Then user lands into the Homepage of the application

    Scenario: Test add to cart functionality
    Then user searched reebok shoe and add that to cart
    
    @smoke
    Scenario: Test add to cart functionality multiple produts
    Then user searched titan watch and add that to cart
    Then user searched apple iphone and add that to cart
    Then user searched puma tshirt and add that to cart
    
    Scenario: Test add to cart functionality multiple produts add and delete
    Then user searched titan watch and add that to cart
    Then user searched apple iphone and add that to cart
    Then user searched puma tshirt and add that to cart
    Then user removes one product and now count of product is 2
    Then user removes one more product and now count of product is 1