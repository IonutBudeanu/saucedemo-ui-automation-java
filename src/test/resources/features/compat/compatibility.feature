@compatibility
Feature: Cross-browser compatibility smoke
  These scenarios are intended to be run on Firefox and Edge.

  Scenario: Login and reach inventory
    Given I am on the login page
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should land on the inventory page

  Scenario: Sorting does not break on other browsers
    Given I am on the login page
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should land on the inventory page
    When I select sort option "Price (low to high)"
    Then items should be sorted by price ascending
