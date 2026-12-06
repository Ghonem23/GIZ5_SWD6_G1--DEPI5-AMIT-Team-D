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
| **Phase 4** | UI Test Automation (POM & BDD) | 14 Days | Selenium Automation Framework, BDD Feature Files |
| **Phase 5** | Performance & Load Testing | 7 Days | JMeter Test Plans (`.jmx`), Summary Report |
| **Phase 6** | CI/CD Pipeline & Tool Integration | 3 Days | Jenkinsfile Pipeline, Traceability Matrix |
| **Phase 7** | System Regression & Retesting | 3 Days | Retest Execution Logs, Final Defect Report |
| **Phase 8** | Document Integration & Final Submission | 2 Days | Integrated Test Plan PDF & Project Package |

---

## 👥 QA Team & Roles (DEPI Project)

- **Ahmed Hussein** — Team Leader / Senior QA Specialist *(Schedule, Strategy, Automation Architecture, Integration)*
- **Shaza Rabee** — QA Engineer / Business Analyst *(Product Analysis, Scope Definition, Manual Test Suite Design)*
- **Esraa Fathy** — QA Engineer / Test Strategist *(SMART Objectives, Quality Metrics, Entry/Exit Criteria)*
- **Alaa Shehata** — QA Engineer / Infrastructure Lead *(Test Environment Setup, DB Configuration, CI/CD Integration)*
- **Madeha Mahmoud** — QA Engineer / Deliverables Lead *(Test Deliverables Tracking, RACI Matrix, Status Reporting)*
- **Toqa Adel** — QA Engineer / Risk Analyst *(Risk Management, Bottlenecks, Contingency Planning)*

---

## 🚀 Running Tests Locally

### Prerequisites
- Java 17 (JDK) & Apache Maven installed
- Node.js & npm
- Docker Desktop (for backend/frontend/PostgreSQL stack)
- Apache JMeter & Postman / Newman CLI

### 1. Clone the Repository
```bash
git clone [https://github.com/Ghonem23/HMS-Software-Testing-Suite.git](https://github.com/Ghonem23/HMS-Software-Testing-Suite.git)
cd HMS-Software-Testing-Suite
```

### 2. Execute UI Automation Suite (Selenium + Cucumber BDD)
```bash
mvn clean test
```

### 3. Execute API Tests via Newman CLI
```bash
newman run collections/HMS_API_Collection.json -e environments/HMS_Local_Env.json -r cli,html
```
## 📄 Documentation & Reports
All official test deliverables, including the finalized Integrated Test Plan (PDF), Jira bug export logs, JMeter execution graphs, and Newman HTML execution reports, are stored under the /docs directory.

<FollowUp>
Would you also like me to generate the full directory tree structure (folder layout) to add right under that documentation section?
</FollowUp>
