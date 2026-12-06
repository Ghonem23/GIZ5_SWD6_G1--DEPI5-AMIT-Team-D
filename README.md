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

# Performance Testing — Hospital Management System (HMS)

Load and performance validation for the Hospital Management System REST API backend using **Apache JMeter 5.6.3**.

## Test Environment & Configuration
* **Target Base URL:** `http://localhost:8080` (Docker containerized Spring Boot + PostgreSQL stack)
* **Tooling:** Apache JMeter `5.6.3`
* **Authentication Flow:** Dynamic JWT extraction via JSON Post-Processor (`$.data.accessToken`) from `POST /api/auth/login`, passed as a `Bearer` token in the `Authorization` header across all protected endpoints.
* **Load Profile:**
  * **Concurrent Virtual Users (Threads):** 25
  * **Ramp-Up Period:** 10 seconds
  * **Loop Count:** 10 iterations per user
  * **Total Requests Executed:** 1,255 samples across 5 core endpoints

## Endpoints Tested
1. `POST /api/auth/login` — Admin authentication & JWT token generation
2. `GET /api/patients` — Retrieve patient directory
3. `GET /api/doctors` — Retrieve doctor directory
4. `GET /api/appointments/patient/1` — Retrieve patient appointment records
5. `GET /api/billing/invoices/patient/1` — Retrieve patient billing invoices

## Load Test Results Summary

| Sampler / Endpoint | # Samples | Average (ms) | Min (ms) | Max (ms) | Std. Dev. | Error % | Throughput |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **POST Login** (`/api/auth/login`) | 251 | 86 | 70 | 112 | 8.10 | 0.00% | 2.1/sec |
| **GET Patients** (`/api/patients`) | 251 | 6 | 4 | 16 | 1.77 | 0.00% | 2.1/sec |
| **GET Doctors** (`/api/doctors`) | 251 | 6 | 4 | 20 | 1.84 | 0.00% | 2.1/sec |
| **GET Patient Appointments** (`/api/appointments/patient/1`) | 251 | 8 | 5 | 24 | 2.35 | 0.00% | 2.1/sec |
| **GET Patient Invoices** (`/api/billing/invoices/patient/1`) | 251 | 6 | 4 | 18 | 1.76 | 0.00% | 2.1/sec |
| **TOTAL** | **1,255** | **22** | **4** | **112** | **32.17** | **0.00%** | **10.3/sec** |

## Key Observations
* **Zero Failures:** 100% success rate (`0.00%` error) across all 1,255 concurrent requests with no connection timeouts, HTTP `5xx` errors, or token expiration issues.
* **Sub-10ms Read Latency:** Authenticated `GET` endpoints averaged `6–8 ms` with peak latencies remaining under `25 ms`.
* **Authentication Overhead:** `POST /api/auth/login` averaged `86 ms` (max `112 ms`), reflecting expected password-hashing and JWT signing overhead under concurrent load.

## Repository Artifacts
* `HMS_Load_Test.jmx` — JMeter test plan with HTTP Request Defaults, JSON Extractor, and Bearer Header Managers
* `load_results.jtl` — Raw execution sample log
* `html_report/index.html` — Interactive Apache JMeter HTML Dashboard Report (APDEX, percentiles, response time & throughput charts)

## How to Reproduce
1. Start the HMS Docker containers (`hms-backend` listening on port `8080`).
2. Run the test plan in non-GUI mode and generate the HTML dashboard:
   ```bash
   jmeter -n -t HMS_Load_Test.jmx -l load_results.jtl -e -o html_report

- Open html_report/index.html in any web browser to inspect full percentile distributions and graphs.

Two ready-to-paste Markdown templates are provided below: a dedicated `PerformanceTesting/README.md` focused purely on the JMeter load testing suite, and a section block you can drop directly into your main root `README.md`.

### 1. Dedicated `PerformanceTesting/README.md`

Save this inside `PerformanceTesting/README.md`:

```markdown
# Performance Testing — Hospital Management System (HMS)

Load and performance validation for the Hospital Management System REST API backend using **Apache JMeter 5.6.3**.

## Test Environment & Configuration
* **Target Base URL:** `http://localhost:8080` (Docker containerized Spring Boot + PostgreSQL stack)
* **Tooling:** Apache JMeter `5.6.3`
* **Authentication Flow:** Dynamic JWT extraction via JSON Post-Processor (`$.data.accessToken`) from `POST /api/auth/login`, passed as a `Bearer` token in the `Authorization` header across all protected endpoints.
* **Load Profile:**
  * **Concurrent Virtual Users (Threads):** 25
  * **Ramp-Up Period:** 10 seconds
  * **Loop Count:** 10 iterations per user
  * **Total Requests Executed:** 1,255 samples across 5 core endpoints

## Endpoints Tested
1. `POST /api/auth/login` — Admin authentication & JWT token generation
2. `GET /api/patients` — Retrieve patient directory
3. `GET /api/doctors` — Retrieve doctor directory
4. `GET /api/appointments/patient/1` — Retrieve patient appointment records
5. `GET /api/billing/invoices/patient/1` — Retrieve patient billing invoices

## Load Test Results Summary

| Sampler / Endpoint | # Samples | Average (ms) | Min (ms) | Max (ms) | Std. Dev. | Error % | Throughput |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **POST Login** (`/api/auth/login`) | 251 | 86 | 70 | 112 | 8.10 | 0.00% | 2.1/sec |
| **GET Patients** (`/api/patients`) | 251 | 6 | 4 | 16 | 1.77 | 0.00% | 2.1/sec |
| **GET Doctors** (`/api/doctors`) | 251 | 6 | 4 | 20 | 1.84 | 0.00% | 2.1/sec |
| **GET Patient Appointments** (`/api/appointments/patient/1`) | 251 | 8 | 5 | 24 | 2.35 | 0.00% | 2.1/sec |
| **GET Patient Invoices** (`/api/billing/invoices/patient/1`) | 251 | 6 | 4 | 18 | 1.76 | 0.00% | 2.1/sec |
| **TOTAL** | **1,255** | **22** | **4** | **112** | **32.17** | **0.00%** | **10.3/sec** |

## Key Observations
* **Zero Failures:** 100% success rate (`0.00%` error) across all 1,255 concurrent requests with no connection timeouts, HTTP `5xx` errors, or token expiration issues.
* **Sub-10ms Read Latency:** Authenticated `GET` endpoints averaged `6–8 ms` with peak latencies remaining under `25 ms`.
* **Authentication Overhead:** `POST /api/auth/login` averaged `86 ms` (max `112 ms`), reflecting expected password-hashing and JWT signing overhead under concurrent load.

## Repository Artifacts
* `HMS_Load_Test.jmx` — JMeter test plan with HTTP Request Defaults, JSON Extractor, and Bearer Header Managers
* `load_results.jtl` — Raw execution sample log
* `html_report/index.html` — Interactive Apache JMeter HTML Dashboard Report (APDEX, percentiles, response time & throughput charts)

## How to Reproduce
1. Start the HMS Docker containers (`hms-backend` listening on port `8080`).
2. Run the test plan in non-GUI mode and generate the HTML dashboard:
   ```bash
   jmeter -n -t HMS_Load_Test.jmx -l load_results.jtl -e -o html_report

```

3. Open `html_report/index.html` in any web browser to inspect full percentile distributions and graphs.

```

---

### 2. Root `README.md` Section Block
Paste this section into your main repository `README.md` alongside your API testing, UI testing, and bug report sections:

```markdown
## Performance Testing (Apache JMeter)

Concurrent load testing was executed against the containerized HMS backend (`http://localhost:8080`) using **Apache JMeter 5.6.3** with **25 virtual users**, a **10-second ramp-up**, and **10 loops** (`1,255` total requests), incorporating dynamic JWT correlation (`$.data.accessToken`).

| Endpoint | Samples | Avg (ms) | Min (ms) | Max (ms) | Error % | Throughput |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: |
| `POST /api/auth/login` | 251 | 86 | 70 | 112 | 0.00% | 2.1/sec |
| `GET /api/patients` | 251 | 6 | 4 | 16 | 0.00% | 2.1/sec |
| `GET /api/doctors` | 251 | 6 | 4 | 20 | 0.00% | 2.1/sec |
| `GET /api/appointments/patient/1` | 251 | 8 | 5 | 24 | 0.00% | 2.1/sec |
| `GET /api/billing/invoices/patient/1` | 251 | 6 | 4 | 18 | 0.00% | 2.1/sec |
| **TOTAL** | **1,255** | **22** | **4** | **112** | **0.00%** | **10.3/sec** |

* **Result:** Passed with `0.00%` error rate, `22 ms` overall average response time, and `10.3 req/sec` aggregate throughput.
* **Deliverables:** Full test plan, raw `.jtl` logs, and the interactive HTML dashboard are located in [`PerformanceTesting/`](./PerformanceTesting/).

```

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
