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
| **Performance Testing** | Apache JMeter 5.6.3 |
| **Environment & Deployment** | Docker, Docker Compose, PostgreSQL 16 |
| **Defect Tracking & Management** | Jira Software |
| **Version Control & CI** | Git, GitHub |

---

## ⚡ Performance & Load Testing (Apache JMeter)
Concurrent load testing was executed against the containerized HMS REST API backend (`http://localhost:8080`) using **Apache JMeter 5.6.3** with **25 virtual users**, a **10-second ramp-up**, and **10 loops** (`1,255` total samples), incorporating dynamic JWT correlation (`$.data.accessToken`) from `POST /api/auth/login`.

### Load Test Results Summary

| Sampler / Endpoint | # Samples | Average (ms) | Min (ms) | Max (ms) | Std. Dev. | Error % | Throughput |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **POST Login** (`/api/auth/login`) | 251 | 86 | 70 | 112 | 8.10 | 0.00% | 2.1/sec |
| **GET Patients** (`/api/patients`) | 251 | 6 | 4 | 16 | 1.77 | 0.00% | 2.1/sec |
| **GET Doctors** (`/api/doctors`) | 251 | 6 | 4 | 20 | 1.84 | 0.00% | 2.1/sec |
| **GET Patient Appointments** (`/api/appointments/patient/1`) | 251 | 8 | 5 | 24 | 2.35 | 0.00% | 2.1/sec |
| **GET Patient Invoices** (`/api/billing/invoices/patient/1`) | 251 | 6 | 4 | 18 | 1.76 | 0.00% | 2.1/sec |
| **TOTAL** | **1,255** | **22** | **4** | **112** | **32.17** | **0.00%** | **10.3/sec** |

### Key Observations
- **Zero Failures:** 100% success rate (`0.00%` error) across all 1,255 concurrent requests with no connection timeouts, HTTP `5xx` errors, or token expiration issues.
- **Sub-10ms Read Latency:** Authenticated `GET` endpoints averaged `6–8 ms` with peak latencies remaining under `25 ms`.
- **Authentication Overhead:** `POST /api/auth/login` averaged `86 ms` (max `112 ms`), reflecting expected password-hashing and JWT signing overhead under concurrent load.
- **Deliverables:** The JMeter test plan (`HMS_Load_Test.jmx`), raw sample logs (`load_results.jtl`), and interactive HTML dashboard (`html_report/index.html`) are available in [`PerformanceTesting/`](./PerformanceTesting/).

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

## 🚀 Running Tests Locally

### Prerequisites
- Java 17 (JDK) & Apache Maven installed
- Node.js & npm
- Docker Desktop (for backend/frontend/PostgreSQL stack)
- Apache JMeter 5.6.3 & Postman / Newman CLI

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

### 4. Execute Performance Tests via Apache JMeter CLI
```bash
cd PerformanceTesting
jmeter -n -t HMS_Load_Test.jmx -l load_results.jtl -e -o html_report
```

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

## 📄 Documentation & Reports
Test deliverables—including test plans, Jira defect logs, JMeter HTML execution reports (PerformanceTesting/html_report/), and Cucumber HTML/JSON execution reports (Sprint 4/target/cucumber-reports/)—are organized across the respective folders in this repository.

---


