@regression
Feature: Burger menu

  Background:
    Given I am on the login page
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should land on the inventory page

  Scenario: Menu can be opened and closed
    When I open the burger menu
    And I close the burger menu

  Scenario Outline: Menu items exist
    Then the menu item "<item>" should exist

    Examples:
      | item            |
      | All Items       |
      | About           |
      | Logout          |
      | Reset App State |

  @compatibility
  Scenario: About navigates away to Sauce Labs
    When I click menu item "About"
    Then I should be on a url containing "saucelabs"

  @smoke
  Scenario: Logout returns to login page
    When I click menu item "Logout"
    Then I should return to the login page

  Scenario: Reset App State clears the cart
    When I add all products to the cart
    Then the cart count should be 6
    When I click menu item "Reset App State"
    Then the cart count should be 0
