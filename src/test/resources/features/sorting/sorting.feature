@regression
Feature: Sorting (Filtering)
  Background:
    Given I am on the login page
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should land on the inventory page

  Scenario: Sort by Name (A to Z)
    When I select sort option "Name (A to Z)"
    Then items should be sorted by name ascending

  Scenario: Sort by Name (Z to A)
    When I select sort option "Name (Z to A)"
    Then items should be sorted by name descending

  Scenario: Sort by Price (low to high)
    When I select sort option "Price (low to high)"
    Then items should be sorted by price ascending

  @compatibility
  Scenario: Sort by Price (high to low)
    When I select sort option "Price (high to low)"
    Then items should be sorted by price descending
