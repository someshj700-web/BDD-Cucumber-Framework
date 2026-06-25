Feature: Account Number Field Validation



  Scenario: Verify account number field with valid input
    Given user is on account page
    When account number should contain only digits
    And account number should not be empty
    And account number length should be 10 digits
    And account number should not be Null