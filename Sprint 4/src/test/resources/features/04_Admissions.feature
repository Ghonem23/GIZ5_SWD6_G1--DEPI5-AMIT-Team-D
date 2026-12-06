Feature: Patient Admissions and Discharge

  Background:
    Given the administrator is logged in on the dashboard

  @Positive @Regression
  Scenario: POS-E2E-01 Admin registers, admits, and discharges a patient
    Given a new test patient is registered for admissions
    When the administrator admits the patient to ward "ICU" for "Post-surgery observation"
    Then the patient admission should appear in ward "ICU" with status "ADMITTED"
    When the administrator discharges the active admission
    Then the admission in ward "ICU" should have status "DISCHARGED"
    When the administrator logs out
    Then the login screen should be displayed

  @Negative @Regression
  Scenario: NEG-E2E-01 Duplicate admission and empty admit form are rejected
    Given a new test patient is registered for admissions
    And the administrator admits the patient to ward "General" for "Observation"
    When the administrator attempts to admit the same patient again to ward "General"
    Then an error toast containing "Patient already admitted" should be displayed
    When the administrator clears and submits an empty admission form
    Then the admission form should fail HTML5 validation and only 1 admission should exist

  @Edge @Regression
  Scenario: EDGE-E2E-01 Special characters, whitespace ward, 255-char ward, and re-admission after discharge
    Given a new test patient with special characters in their name is registered
    When the administrator attempts to admit the patient to a whitespace-only ward
    Then a validation toast containing "must not be blank" should be displayed
    When the administrator admits the patient to a 255-character ward
    Then the 255-character ward admission should be listed as "ADMITTED"
    When the administrator discharges the active admission
    And the administrator re-admits the same patient to ward "A" for "Re-admission"
    Then the patient admission history should contain both "DISCHARGED" and "ADMITTED" records