@regression
Feature: Cart operations
  Background:
    Given I am on the login page
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should land on the inventory page

  Scenario: Add all products to cart and remove from cart
    When I add all products to the cart
    And I open the cart
    Then the cart should contain 6 items
    When I remove all items from the cart
    Then the cart should contain 0 items

  Scenario: Add all products and remove from inventory page
    When I add all products to the cart
    Then the cart count should be 6
    When I remove all items from inventory
    Then the cart count should be 0
