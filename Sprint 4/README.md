
# Hospital Management System (HMS) - Automation Testing Framework

![Java](https://img.shields.io/badge/Java-17-orange)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-green)
![TestNG](https://img.shields.io/badge/TestNG-Testing-red)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![Tests](https://img.shields.io/badge/Tests-24%2F24%20Passed-brightgreen)

## 1. Project Overview

This project provides a UI automation testing framework for the Hospital Management System (HMS), developed as part of the Digital Egypt Pioneers Initiative (DEPI) Software Testing graduation project.

The framework is designed to validate critical hospital management workflows using Selenium WebDriver, Java, and TestNG.

It follows the Page Object Model (POM) design pattern to improve maintainability, reusability, scalability, and separation of responsibilities.

The automation testing deliverables are located under Sprint 4.

### Project Objectives

- Automate critical HMS business workflows.
- Validate administrator authentication and module navigation.
- Cover positive, negative, and edge-case scenarios.
- Reduce repetitive manual regression testing.
- Establish a reusable and maintainable automation framework.
- Generate execution reports and capture screenshots on failure.
- Support collaborative development through Git and GitHub.

## 2. Technology Stack

| Technology | Purpose |
|---|---|
| Java JDK 17 | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and assertions |
| Apache Maven | Dependency management and test execution |
| Page Object Model | Automation design pattern |
| IntelliJ IDEA | Development environment |
| Git | Version control |
| GitHub | Repository management and collaboration |
| Docker | Local HMS application environment |

## 3. Automation Scope

The automated tests cover the following areas:

- Application smoke testing.
- Administrator authentication.
- Administrator session verification.
- Module navigation.
- Doctors management.
- Patients management.
- Admissions management.
- Billing management.
- Appointments management.

All module-specific automation scenarios are executed using the Administrator role.

## 4. Framework Architecture

The framework separates browser management, configuration, reusable actions, page objects, test scenarios, and reporting responsibilities.

```mermaid
flowchart TD
    A[Maven Test Execution] --> B[TestNG Suite]
    B --> C[Test Classes]
    C --> D[AdminBaseTest]
    D --> E[BaseTest]
    E --> F[DriverFactory]
    F --> G[Selenium WebDriver]
    C --> H[Page Objects]
    H --> I[BasePage]
    I --> G
    G --> J[HMS Application]
    K[ConfigReader] --> F
    K --> I
    B --> L[TestListener]
    L --> M[ScreenshotUtils]
    B --> N[Test Reports]
```

### Shared Framework Components

| Component | Responsibility |
|---|---|
| DriverFactory | Browser initialization, management, and termination |
| ConfigReader | Reading framework configuration |
| BaseTest | Test setup and teardown |
| AdminBaseTest | Shared administrator authentication |
| BasePage | Reusable Selenium actions and explicit waits |
| LoginPage | Login page interactions |
| DashboardPage | Administrator dashboard and module navigation |
| TestListener | Test execution event handling |
| ScreenshotUtils | Screenshot capture on test failure |
| testng.xml | Centralized test suite configuration |
| pom.xml | Maven dependencies and build configuration |

## 5. Framework Features

- Centralized WebDriver management.
- Reusable base test and page classes.
- Page Object Model architecture.
- Environment-based credential management.
- Configurable browser and application URL.
- Explicit waits and synchronization.
- Shared administrator authentication.
- Shared module navigation.
- Independent module packages.
- Positive, negative, and edge-case scenarios.
- Automatic failure screenshots during configured suite execution.
- TestNG and Maven execution reports.
- Sequential test execution.
- Chrome support.

Edge and Firefox configurations are available in the framework but have not been verified.

## 6. Project Structure

```text
Sprint 4/
  HMS-Automation/
    src/
      test/
        java/
          com/hms/
            base/
              AdminBaseTest.java
              BasePage.java
              BaseTest.java

            config/
              ConfigReader.java

            driver/
              DriverFactory.java

            listeners/
              TestListener.java

            pages/
              LoginPage.java
              DashboardPage.java

              doctors/
                DoctorsPage.java

              patients/
                PatientsPage.java

              admissions/
                AdmissionsPage.java
                AdmissionsPageBase.java
                PatientSetupPage.java

              billing/
                BillingPage.java

              appointments/
                AppointmentsPage.java

            tests/
              SmokeTest.java
              LoginTest.java
              AdminSessionTest.java
              NavigationTest.java

              doctors/
                DoctorsTest.java

              patients/
                PatientsTest.java

              admissions/
                AdmissionsBaseTest.java
                PositiveAdmissionE2ETest.java
                NegativeAdmissionE2ETest.java
                EdgeCaseAdmissionE2ETest.java

              billing/
                BillingE2ETest.java

              appointments/
                AppointmentsTest.java

            utils/
              ScreenshotUtils.java

              admissions/
                AdmissionTestData.java

        resources/
          config.properties

    pom.xml
    testng.xml
    .gitignore
    README.md
```

## 7. Automated Test Coverage

The complete automation suite contains 24 automated test methods distributed across six test groups.

| Test Group | Automated Tests |
|---|---:|
| Core Framework | 9 |
| Doctors | 3 |
| Patients | 3 |
| Admissions | 3 |
| Billing | 3 |
| Appointments | 3 |
| Total | 24 |

### 7.1 Core Framework Tests

| Scenario | Test Type |
|---|---|
| Verify HMS application opens successfully | Smoke |
| Verify successful administrator login | Functional |
| Verify administrator session readiness | Functional |
| Verify Doctors navigation | Navigation |
| Verify Patients navigation | Navigation |
| Verify Admissions navigation | Navigation |
| Verify Billing navigation | Navigation |
| Verify Appointments navigation | Navigation |
| Verify Overview navigation | Navigation |

### 7.2 Doctors Module

| Scenario | Test Type |
|---|---|
| Create a doctor with valid data and verify persistence after refresh | Positive |
| Verify duplicate doctor email is rejected | Negative |
| Verify double-clicking Create Doctor creates only one record | Edge Case |

The tests verify doctor information, duplicate prevention, record count, and persistence where applicable.

### 7.3 Patients Module

| Scenario | Test Type |
|---|---|
| Create a patient using valid information | Positive |
| Verify an empty patient name prevents patient creation | Negative |
| Verify a patient phone number containing 15 digits is accepted | Edge Case |

### 7.4 Admissions Module

| Scenario | Test Type |
|---|---|
| Register, admit, and discharge a patient successfully | Positive |
| Verify duplicate admission and empty form submissions are rejected | Negative |
| Verify ward boundary values, special characters, and patient readmission after discharge | Edge Case |

The admissions tests include patient registration as a precondition and verify admission status transitions.

### 7.5 Billing Module

| Scenario | Test Type |
|---|---|
| Create, load, and pay an invoice successfully | Positive |
| Verify invalid invoices with missing, zero, or negative values are not saved | Negative |
| Verify minimum tested invoice amount and Arabic description handling | Edge Case |

The billing tests verify invoice creation, payment status, validation, and persistence where applicable.

### 7.6 Appointments Module

| Scenario | Test Type |
|---|---|
| Book a valid appointment and verify it appears in the patient appointment list | Positive |
| Verify an appointment with a past date is rejected | Negative |
| Verify double booking for the same doctor and time is prevented | Edge Case |

## 8. ## Team Members & Contributions

| Team Member | Role | Contributions |
|---|---|---|
| Alaa | Team Leader, Test Lead & Scrum Master | Automation framework design and implementation, core test development, Doctors module automation, team coordination, code integration, final regression testing, GitHub repository management, and documentation. |
| Esraa | Automation Tester | Patients module automation, covering positive, negative, and edge-case scenarios. |
| Toqa | Automation Tester | Admissions module automation, covering patient admission, discharge, validation, and readmission scenarios. |
| Shaza | Automation Tester | Billing module automation, covering invoice creation, payment, invalid inputs, and boundary-value scenarios. |
| Madeha | Automation Tester | Appointments module automation, covering appointment booking, past-date validation, and double-booking prevention. |

All team members contributed to the implementation of
the HMS UI Automation Testing project using Selenium
WebDriver, Java, TestNG, Maven, and the Page Object
Model (POM) design pattern.
The five module implementations were developed on separate feature branches and integrated into a centralized automation suite.

## 9. Installation and Setup

### 9.1 Prerequisites

Ensure the following tools are installed:

- Java JDK 17.
- Apache Maven.
- Google Chrome.
- Git.
- IntelliJ IDEA or another compatible Java IDE.
- Docker Desktop for the local HMS application environment.

Verify Java, Maven, and Git:

```powershell
java -version
mvn -version
git --version
```

Ensure Maven is using Java 17.

### 9.2 Clone the Repository

```powershell
git clone https://github.com/Alaa2391/DEPI_GIZ5_SWD6_Final-Project_Team1_-Hospital-Mangement-System-.git HMS-Team-Repository
```

Navigate to the automation project:

```powershell
cd "HMS-Team-Repository/Sprint 4/HMS-Automation"
```

Open the HMS-Automation folder as a Maven project in IntelliJ IDEA.

Reload the Maven project to resolve the required dependencies.

Selenium Manager handles browser driver resolution.

### 9.3 Start the HMS Application

Navigate to the local HMS application source directory containing its Docker Compose configuration.

Start the application services:

```powershell
docker compose up -d
```

Verify the service status:

```powershell
docker compose ps
```

Ensure the required frontend, backend, and database services are running.

Open the application in the browser:

```text
http://localhost:5173
```

The application must be running before executing the automation tests.

### 9.4 Framework Configuration

The framework configuration file is located at:

```text
src/test/resources/config.properties
```

Default configuration:

```properties
base.url=http://localhost:5173
browser=chrome
explicit.wait=10
```

| Property | Description |
|---|---|
| base.url | HMS application URL |
| browser | Browser used for test execution |
| explicit.wait | Explicit wait timeout in seconds |

### 9.5 Administrator Credentials

Set the following environment variables using valid local HMS administrator credentials.

```powershell
$env:HMS_USERNAME = "your_admin_username"
$env:HMS_PASSWORD = "your_admin_password"
```

These commands configure credentials for the current PowerShell session.

For execution through IntelliJ IDEA, configure the same variables in the relevant Run Configuration or Windows user environment variables.

Never commit actual passwords or credentials to GitHub.

### 9.6 Test Data Preconditions

Before executing the complete automation suite:

- Ensure a valid administrator account is available.
- Ensure the application and database services are running.
- Ensure patients named `sara` and `manal` are available for the Billing scenarios.
- Ensure at least two selectable patients and one selectable doctor are available for independent Appointments execution.
- Use a dedicated testing environment containing synthetic test data.

Some scenarios generate unique test data dynamically to reduce conflicts between executions.

## 10. Test Execution

All Maven commands must be executed from the HMS-Automation directory.

### 10.1 Run the Complete Automation Suite

```powershell
mvn clean test
```

This command executes the configured TestNG suite, including all core and module-specific tests.

### 10.2 Run Core Tests

```powershell
mvn test "-Dtest=SmokeTest,LoginTest,AdminSessionTest,NavigationTest"
```

### 10.3 Run Doctors Tests

```powershell
mvn test "-Dtest=DoctorsTest"
```

### 10.4 Run Patients Tests

```powershell
mvn test "-Dtest=PatientsTest"
```

### 10.5 Run Admissions Tests

```powershell
mvn test "-Dtest=PositiveAdmissionE2ETest,NegativeAdmissionE2ETest,EdgeCaseAdmissionE2ETest"
```

### 10.6 Run Billing Tests

```powershell
mvn test "-Dtest=BillingE2ETest"
```

### 10.7 Run Appointments Tests

```powershell
mvn test "-Dtest=AppointmentsTest"
```

### 10.8 Run an Individual Test Method

```powershell
mvn test "-Dtest=DoctorsTest#addDoctorWithValidDataAndVerifyPersistence"
```

Individual class or method execution may bypass the listener configured in testng.xml.

## 11. TestNG Suite Configuration

The central testng.xml file organizes execution into six test groups:

1. Core Framework Tests.
2. Doctors Module Tests.
3. Patients Module Tests.
4. Admissions Module Tests.
5. Billing Module Tests.
6. Appointments Module Tests.

The suite uses sequential execution to reduce potential conflicts involving shared application data.

## 12. Test Reports and Screenshots

### 12.1 Test Reports

Maven Surefire and TestNG generate execution reports under:

```text
target/surefire-reports/
```

Available reports include:

- TestNG HTML report.
- Emailable HTML report.
- XML execution results.
- Maven Surefire test summaries.

Open the main HTML report:

```powershell
Invoke-Item ".\target\surefire-reports\index.html"
```

Open the emailable report:

```powershell
Invoke-Item ".\target\surefire-reports\emailable-report.html"
```

### 12.2 Failure Screenshots

Failure screenshots captured during configured suite execution are stored under:

```text
target/screenshots/
```

Screenshots support failure investigation and debugging.

Generated reports and screenshots are excluded from version control.

Running Maven clean removes previous generated reports and screenshots.

## 13. Final Test Execution Results

The latest verified full automation suite was executed on December 6, 2026, using Chrome and the local HMS environment.

| Metric | Result |
|---|---|
| Total Automated Tests | 24 |
| Passed | 24 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Pass Rate | 100% |
| Maven Execution Time | 1 minute 57 seconds |
| Build Status | SUCCESS |

### Results by Module

| Test Group | Total | Passed | Failed | Status |
|---|---:|---:|---:|---|
| Core Framework | 9 | 9 | 0 | PASSED |
| Doctors | 3 | 3 | 0 | PASSED |
| Patients | 3 | 3 | 0 | PASSED |
| Admissions | 3 | 3 | 0 | PASSED |
| Billing | 3 | 3 | 0 | PASSED |
| Appointments | 3 | 3 | 0 | PASSED |
| Total | 24 | 24 | 0 | PASSED |

### Maven Execution Summary

```text
Tests run: 24, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS

Total time: 01:57 min
Finished at: 2026-12-06T14:49:01+02:00
```

The reported pass rate applies to the executed automation suite and does not represent complete application test coverage.

## 14. Development Guidelines

- Extend AdminBaseTest for administrator module tests.
- Extend BasePage when creating Page Object classes.
- Use DashboardPage for module navigation.
- Keep locators and UI actions inside Page Object classes.
- Keep assertions and test scenarios inside test classes.
- Prefer explicit waits instead of Thread.sleep().
- Generate unique test data where appropriate.
- Minimize dependencies between test cases.
- Avoid hardcoding credentials.
- Do not modify shared framework components without team coordination.
- Register new test classes in testng.xml.
- Verify module tests before integration.
- Execute regression testing after integration.
- Do not commit generated reports, screenshots, or IDE files.

## 15. Git and Collaboration Workflow

The project uses feature branches to support independent development and controlled integration.

For future development:

```powershell
git switch main
git pull --ff-only origin main
git switch -c feature/your-task-name
```

Develop and verify the required changes on the feature branch.

Review changes:

```powershell
git status
git diff
```

Commit the required files and push the feature branch.

Create a Pull Request for review and integration.

Do not push directly to main.

## 16. Known Limitations

- Automated functional coverage is limited to the implemented scenarios.
- Module-specific tests cover the Administrator role only.
- Chrome is the verified execution browser.
- Edge and Firefox configurations have not been validated.
- Tests require a running HMS application and database environment.
- Some scenarios depend on existing test data.
- Some scenarios create persistent records without automated cleanup.
- Repeated executions may increase the amount of test data.
- Parallel execution has not been validated.
- Long-term execution stability has not been established.
- The automated suite does not include direct API testing, SQL testing, performance testing, or security testing.
- A successful automation execution does not guarantee that the application is defect-free.

## 17. Future Improvements

- Expand functional and regression test coverage.
- Introduce automated test data setup and cleanup.
- Reduce dependencies on existing database records.
- Extend role-based access coverage.
- Validate cross-browser execution.
- Improve synchronization and test stability.
- Integrate automated execution with CI/CD pipelines.
- Expand reporting and execution history tracking.

## 18. Project Information

- Project: Hospital Management System (HMS).
- Program: Digital Egypt Pioneers Initiative (DEPI).
- Track: Software Testing.
- Team: GIZ5-SWD6-Team1.
- Deliverable: Sprint 4 - UI Automation Testing.
- Design Pattern: Page Object Model.
- Latest Verified Automation Result: 24/24 Passed.

Developed collaboratively as part of the DEPI Software Testing graduation project.
