Feature: Admin Authentication and Console Navigation

  @Smoke @Regression
  Scenario: HMS application opens with expected title
    Given the user opens the HMS application
    Then the page title should be "HMS Control Center"

  @Smoke @Regression
  Scenario: Successful Administrator login
    Given the user opens the HMS application
    When the user logs in with valid administrator credentials
    Then the Administrator Console dashboard should be displayed

  @Regression
  Scenario Outline: Navigate across all Administrator Console modules
    Given the administrator is logged in on the dashboard
    When the administrator navigates to the "<Module>" module
    Then the "<Module>" navigation tab should be active

    Examples:
      | Module       |
      | Doctors      |
      | Patients     |
      | Admissions   |
      | Appointments |
      | Billing      |
      | Overview     |