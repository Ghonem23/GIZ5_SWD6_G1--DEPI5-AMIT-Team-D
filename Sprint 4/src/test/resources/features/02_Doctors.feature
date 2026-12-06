Feature: Doctors Management

  Background:
    Given the administrator is logged in on the dashboard
    And the administrator navigates to the "Doctors" module

  @Positive @Regression
  Scenario: TC-01 & TC-03 Add a doctor with valid data and verify persistence
    When the administrator adds a doctor named "Dr. Automation Happy" specialized in "Cardiology" with a unique email
    Then the doctor should appear once in the directory and persist after refresh

  @Negative @Regression
  Scenario: TC-09 Reject duplicate doctor email
    Given a doctor named "Dr. Original" specialized in "Cardiology" exists with a unique email
    When the administrator attempts to add another doctor "Dr. Duplicate" specialized in "Neurology" with the same email
    Then a duplicate doctor email toast should be displayed and only the original doctor remains

  @Edge @Regression
  Scenario: TC-14 Double-click Create Doctor creates only one record
    When the administrator fills the doctor form for "Dr. Automation Edge" specialized in "Dermatology" and double-clicks Create Doctor
    Then the doctor should appear once in the directory and persist after refresh