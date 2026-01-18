@regression
Feature: Authentication
  In order to use the application
  As a shopper
  I want to authenticate and handle authentication failures

  Background:
    Given I am on the login page

  @smoke
  Scenario: Standard user can log in
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should land on the inventory page

  Scenario Outline: Valid users can log in
    When I log in with username "<user>" and password "secret_sauce"
    Then I should land on the inventory page

    Examples:
      | user                  |
      | standard_user          |

  @known_bug
  Scenario Outline: Special users can log in (tracked as known_bug)
    When I log in with username "<user>" and password "secret_sauce"
    Then I should land on the inventory page

    Examples:
      | user                    |
      | problem_user            |
      | performance_glitch_user |
      | error_user              |
      | visual_user             |

  Scenario: Locked out user cannot log in
    When I log in with username "locked_out_user" and password "secret_sauce"
    Then I should see a login error containing "locked out"

  @negative
  Scenario: Invalid password is rejected
    When I log in with username "standard_user" and password "wrong_password"
    Then I should see a login error containing "do not match"

  @negative
  Scenario: Missing username is rejected
    When I log in with username "" and password "secret_sauce"
    Then I should see a login error containing "Username"
