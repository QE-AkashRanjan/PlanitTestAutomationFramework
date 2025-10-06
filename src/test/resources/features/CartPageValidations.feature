@CartPageValidations
Feature: Cart Page Validations

  Scenario: Cart Page validations for buying products
    Given the user is on the Home page
    And user navigates to Shop page
    And user buys following products
    | productQuantity |   productName   |
    |       2         |   Stuffed Frog  |
    |       5         |   Fluffy Bunny  |
    |       3         |  Valentine Bear |
    And user navigates to Cart page
    Then validate that subtotal of each product is correct
    And validate that price for each product is correct
    And validate that total is equal to the sum of sub totals