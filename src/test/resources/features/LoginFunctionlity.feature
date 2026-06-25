
Feature: Login functionality

  Scenario Outline: Login with multiple data
    Given User is on login page
    When User enters "<username>" and "<password>"
    Then User should see "<result>"

    Examples:
      | username | password | result            |
      | admin    | admin123 | success           |
      | admin    | wrong    | error message     |
      | blank    | blank    | validation error  |