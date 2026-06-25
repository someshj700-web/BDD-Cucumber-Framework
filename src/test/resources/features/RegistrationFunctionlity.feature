Feature: Registration functionality

 @smoke
  Scenario: User registers with multiple details

    Given user is on registration page

    When user enters registration details
      | First Name | Last Name | E-Mail | Telephone | Password | PasswordConfirm |
      | Rahul | Patil | pavan22@test.com | 9403443233 | Pass@1234 | Pass@1234        |
