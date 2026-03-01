Feature: Amazon Add To Cart

  Scenario: User searches and adds product to cart
    Given User is on Amazon homepage
    When User searches for "laptop"
    And User selects the first product
    And User adds product to cart
    Then Product should be added successfully