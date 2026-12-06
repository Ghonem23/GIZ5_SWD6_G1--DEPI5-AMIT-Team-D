Feature: Patients Management

  Background:
    Given the administrator is logged in on the dashboard
    And the administrator navigates to the "Patients" module

  @Positive @Regression
  Scenario: Create a patient with valid data
    When the administrator creates a patient named "Youssef Mahmoud" with phone "01198765432" and date of birth "1992-05-14"
    Then the patient "Youssef Mahmoud" with phone "01198765432" should appear in the patients table

  @Negative @Regression
  Scenario: Empty patient name should not create a patient
    When the administrator submits the patient form without a name using phone "01198765432" and date of birth "1992-05-14"
    Then no new patient row should be added to the table

  @Edge @Regression
  Scenario: Phone number with 15 digits boundary is accepted
    When the administrator creates a patient named "Salma Hassan" with phone "015987654321098" and date of birth "1995-11-03"
    Then the patient "Salma Hassan" with phone "015987654321098" should appear in the patients table