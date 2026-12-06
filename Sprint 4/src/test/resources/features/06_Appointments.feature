Feature: Appointments Scheduling

  Background:
    Given the administrator is logged in on the dashboard
    And the administrator navigates to the "Appointments" module

  @Positive @Regression
  Scenario: TC-03 Booking with valid data shows the appointment under Appointments by Patient
    When the administrator books an appointment for patient 1 with doctor 1 at a valid future slot with prefix "AUTO-POS"
    Then the booked appointment should appear in patient 1 appointments list

  @Negative @Regression
  Scenario: TC-11 Booking with a past date is rejected and not saved
    When the administrator attempts to book an appointment for patient 1 with doctor 1 in the past with prefix "AUTO-NEG"
    Then a message containing "future" should be displayed and the appointment should not be saved

  @Edge @Regression
  Scenario: TC-12 Double booking the same doctor at the same date and time is prevented
    When the administrator books an initial appointment for patient 1 with doctor 1 at a future slot
    And the administrator attempts to book patient 2 with doctor 1 at the exact same slot
    Then a conflict message containing "already has an appointment" should be displayed and patient 2 booking should not be saved