@regression
Feature: Checkout and place order

  Background:
    Given I am on the login page
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should land on the inventory page

  @smoke
  Scenario: Place order (happy path)
    When I add all products to the cart
    And I open the cart
    Then the cart should contain 6 items
    When I start checkout
    And I enter checkout info first name "John", last name "Doe", zip "12345"
    And I continue checkout
    Then I should be on checkout overview
    When I finish the order
    Then I should see an order confirmation message containing "Thank"

  @negative
  Scenario Outline: Required fields are validated on checkout step one
    When I add all products to the cart
    And I open the cart
    When I start checkout
    And I enter checkout info first name "<first>", last name "<last>", zip "<zip>"
    And I continue checkout
    Then I should see a checkout error containing "<message>"

    Examples:
      | first | last | zip   | message                  |
      |       | Doe  | 12345 | First Name is required   |
      | John  |      | 12345 | Last Name is required    |
      | John  | Doe  |       | Postal Code is required  |

  @compatibility
  Scenario: Place order with all products (end-to-end)
    When I add all products to the cart
    And I open the cart
    Then the cart should contain 6 items
    When I start checkout
    And I enter checkout info first name "Jane", last name "Smith", zip "54321"
    And I continue checkout
    Then I should be on checkout overview
    When I finish the order
    Then I should see an order confirmation message containing "Thank"
