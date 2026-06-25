Feature: Dashboard Feature

  Background:
    Given user launches browser
    And user logs into application

  Scenario: Verify dashboard title
    Then dashboard title should be visible

  Scenario: Verify dashboard widgets
    Then dashboard widgets should be displayed

