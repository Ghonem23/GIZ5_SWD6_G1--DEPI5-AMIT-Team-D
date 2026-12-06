# Hospital Management System (HMS) — End-to-End QA & Software Testing Suite

![Project Type](https://img.shields.io/badge/Project-DEPI%20Graduation%20Project-blue)
![Testing Types](https://img.shields.io/badge/Testing-Manual%20%7C%20API%20%7C%20UI%20Automation%20%7C%20Performance-green)
![Tech Stack](https://img.shields.io/badge/Stack-Java%2017%20%7C%20Selenium%20%7C%20TestNG%20%7C%20Cucumber%20BDD%20%7C%20Postman%20%7C%20JMeter-orange)

## 📌 Project Overview
This repository contains the end-to-end Quality Assurance and Software Testing suite for the **Hospital Management System (HMS)**, developed as part of the Digital Egypt Pioneers Initiative (DEPI) Software Testing track.

The system under test (SUT) is a full-stack hospital management web application designed to digitize administrative workflows, role-based access control (RBAC), doctor and patient management, patient admissions and discharges, appointment scheduling, billing, and transactional notifications.

---

## 🏗 System Architecture Under Test
- **Frontend:** React + Vite (served via NGINX in Docker)
- **Backend:** Java 17, Spring Boot 3 (Web, Data JPA, Spring Security + JWT)
- **Database:** PostgreSQL 16
- **External Integrations:** Google OAuth 2.0, WhatsApp Notification Outbox Worker

---

## 🧪 Testing Scope & Methodology
The QA strategy spans multiple testing layers to validate functional accuracy, security, data integrity, and system performance:

1. **Requirements Analysis & Manual Testing:** Comprehensive test case design covering core administrative and clinical workflows (positive, negative, and boundary scenarios).
2. **Backend API Testing:** Functional, authentication, RBAC, and JSON payload validation using **Postman** and automated CLI runs via **Newman**.
3. **UI Test Automation (Sprint 4):** Automated end-to-end regression suite (**23 Gherkin scenarios**) built with **Java 17**, **Selenium WebDriver**, **TestNG**, and **Cucumber BDD** following the **Page Object Model (POM)** design pattern.
4. **Performance & Load Testing:** Baseline, load, and stress testing using **Apache JMeter**.
5. **Defect Management & Traceability:** Centralized defect tracking, severity classification, and sprint traceability using **Jira Software**.

---

## 🛠 Technology Stack & Tools

| Domain | Tools & Technologies |
| :--- | :--- |
| **Language & Build** | Java 17, Apache Maven |
| **UI Automation** | Selenium WebDriver, TestNG, Cucumber BDD, Page Object Model (POM) |
| **API Testing** | Postman, Newman CLI, Swagger UI / OpenAPI |
| **Performance Testing** | Apache JMeter |
| **Environment & Deployment** | Docker, Docker Compose, PostgreSQL 16 |
| **Defect Tracking & Management** | Jira Software |
| **Version Control & CI** | Git, GitHub |

---

## 📂 Sprint 4 UI Automation Architecture

```text
Sprint 4/
├── pom.xml
├── testng.xml
└── src/test/
    ├── java/com/hms/
    │   ├── base/             # BaseTest, AdminBaseTest, and BasePage (React input & wait helpers)
    │   ├── config/           # Configuration loader (config.properties & env overrides)
    │   ├── driver/           # Thread-safe WebDriver lifecycle management
    │   ├── hooks/            # Cucumber Before/After hooks and screenshot capture on failure
    │   ├── listeners/        # TestNG execution listeners
    │   ├── pages/            # Page Objects (Login, Dashboard, Doctors, Patients, Admissions, Appointments, Billing)
    │   ├── runners/          # Cucumber-TestNG runner (TestRunner)
    │   ├── stepdefinitions/  # Gherkin step definitions and shared TestContext
    │   ├── tests/            # Standalone TestNG E2E verification suites
    │   └── utils/            # Screenshot utilities and dynamic test data builders
    └── resources/
        ├── config.properties
        └── features/         # 01_AuthenticationAndNavigation through 06_Appointments (23 scenarios)

```

---

## 📅 Project Milestones & Execution Schedule

| Phase | Activity | Duration | Deliverables |
| :---: | :--- | :---: | :--- |
| **Phase 1** | Environment Setup & Requirements Analysis | 2 Days | Environment Baseline, Requirements Matrix |
| **Phase 2** | Manual Testing & Test Case Design | 10 Days | Manual Test Suites, Bug Reports |
| **Phase 3** | API Testing (Postman & Newman) | 7 Days | Postman Collections, Newman CLI Reports |
| **Phase 4** | UI Test Automation (POM & BDD) | 14 Days | Selenium/TestNG/Cucumber Framework, BDD Feature Files |
| **Phase 5** | Performance & Load Testing | 7 Days | JMeter Test Plans (`.jmx`), Summary Report |
| **Phase 6** | CI/CD Pipeline & Tool Integration | 3 Days | Jenkinsfile Pipeline, Traceability Matrix |
| **Phase 7** | System Regression & Retesting | 3 Days | Retest Execution Logs, Final Defect Report |
| **Phase 8** | Document Integration & Final Submission | 2 Days | Integrated Test Plan PDF & Project Package |

---

## 👥 Author & QA Lead

- **Ahmed Hussein** — QA Engineer & Team Lead (Test Strategy, Automation Architecture, API & UI Automation, Performance Testing, Integration)*

---

## 🚀 Running Tests Locally

### Prerequisites
- Java 17 (JDK) & Apache Maven installed
- Node.js & npm
- Docker Desktop (for backend/frontend/PostgreSQL stack)
- Apache JMeter & Postman / Newman CLI

### 1. Clone the Repository
```bash
git clone [https://github.com/Ghonem23/GIZ5_SWD6_G1--DEPI5-AMIT-Team-D.git](https://github.com/Ghonem23/GIZ5_SWD6_G1--DEPI5-AMIT-Team-D.git)
cd GIZ5_SWD6_G1--DEPI5-AMIT-Team-D
```

### 2. Execute UI Automation Suite (Sprint 4 — Selenium + TestNG + Cucumber BDD)

- Windows (Command Prompt):

```bash
cd "Sprint 4"
set "HMS_USERNAME=admin"
set "HMS_PASSWORD=admin123"
mvn clean test
```

- Windows (PowerShell):

```bash
cd "Sprint 4"
$env:HMS_USERNAME="admin"
$env:HMS_PASSWORD="admin123"
mvn clean test
```

- Linux / macOS:

```bash
cd "Sprint 4"
export HMS_USERNAME=admin
export HMS_PASSWORD=admin123
mvn clean test
```

### 3. Execute API Tests via Newman CLI
```bash
newman run collections/HMS_API_Collection.json -e environments/HMS_Local_Env.json -r cli,html
```
## 📄 Documentation & Reports
Test deliverables—including test plans, Jira defect logs, JMeter execution summaries, and Cucumber HTML/JSON execution reports (Sprint 4/target/cucumber-reports)—are organized across the respective sprint folders in this repository.
---

### How to Apply and Push This `README.md`

```bat
git add "Sprint 4/README.md"
git commit -m "Update README with Sprint 4 architecture and remove former team members"
git push origin main
```
