# OsmosAI — Lead Manager Test Automation Framework

A comprehensive **API + UI** test automation framework for the [Lead Manager Application](https://v0-lead-manager-app.vercel.app), built with **Gauge**, **REST Assured**, **Selenium WebDriver**, and **Java 11**.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Tools and Frameworks Used](#tools-and-frameworks-used)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Project Structure](#project-structure)
- [Configuration](#configuration)
- [How to Execute Automated Tests](#how-to-execute-automated-tests)
  - [Run All Tests](#run-all-tests)
  - [Run API Tests Only](#run-api-tests-only)
  - [Run UI Tests Only](#run-ui-tests-only)
  - [Run via Maven](#run-via-maven)
  - [Run from IntelliJ IDEA](#run-from-intellij-idea)
- [Test Reports](#test-reports)
- [Application Under Test](#application-under-test)
- [Test Credentials](#test-credentials)
- [Architecture & Design Patterns](#architecture--design-patterns)

---

## Project Overview

This framework automates end-to-end testing for the Lead Manager application, covering:

| Module | Description |
|--------|-------------|
| **API Testing** | Login, Get Leads (paginated), Create Lead — positive, negative, and edge-case scenarios |
| **UI Testing** | Login → Dashboard → Create Lead → Verify Lead in List — end-to-end browser automation |

**Key Highlights:**
- 43+ API test scenarios (login, CRUD, validation, authorization)
- 8 UI test scenarios (login flows, lead creation, role-based access)
- Strategy pattern for pluggable authentication (Bearer Token / No Auth)
- Factory pattern for service and auth strategy creation
- Page Object Model for UI automation
- Environment-based configuration (QA, default, Firefox)
- HTML report generation after every run

---

## Tools and Frameworks Used

| Tool / Framework | Version | Purpose |
|-----------------|---------|---------|
| **Java** | 11 | Programming language |
| **Gauge** | Latest (CLI) | BDD-style test runner and specification engine |
| **gauge-java** | 0.11.2 | Gauge plugin for Java step implementations |
| **gauge-maven-plugin** | 1.6.3 | Maven integration for Gauge execution |
| **REST Assured** | 6.0.0 | REST API testing and HTTP client |
| **Selenium WebDriver** | 3.12.0 | Browser automation for UI tests |
| **WebDriverManager** | 6.1.0 | Automatic browser driver management (Chrome, Firefox) |
| **Jackson** | 2.18.3 / 2.20 | JSON serialization and deserialization |
| **TestNG** | 7.10.2 | Assertions library |
| **AssertJ** | 3.27.7 | Fluent assertions |
| **Maven** | 3.x | Build and dependency management |
| **SLF4J** | 2.0.17 | Logging facade |
| **HTML Report** | (Gauge plugin) | Auto-generated test execution reports |

---

## Prerequisites

Ensure the following are installed on your machine:

| Requirement | Installation |
|-------------|-------------|
| **Java JDK 11+** | [Download](https://adoptium.net/) — Verify: `java -version` |
| **Apache Maven 3.x** | [Download](https://maven.apache.org/download.cgi) — Verify: `mvn -version` |
| **Gauge CLI** | [Download](https://docs.gauge.org/getting_started/installing-gauge) — Verify: `gauge -version` |
| **Gauge Java Plugin** | Install: `gauge install java` |
| **Gauge HTML Report Plugin** | Install: `gauge install html-report` |
| **Google Chrome** (for UI tests) | [Download](https://www.google.com/chrome/) |

---

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd osmosai
```

### 2. Install Gauge Plugins

```bash
gauge install java
gauge install html-report
```

### 3. Install Maven Dependencies

```bash
mvn clean compile
```

This downloads all required libraries (REST Assured, Selenium, Jackson, etc.) and compiles the project.

### 4. Verify Setup

```bash
gauge -version
mvn -version
java -version
```

Expected output should show Gauge CLI, Maven 3.x, and Java 11+.

### 5. (Optional) Configure Environment

Edit `src/main/resources/env/qa/config.properties` to change:

```properties
# API base URL
base.url = https://v0-lead-manager-app.vercel.app/api

# UI base URL
ui.base.url = https://v0-lead-manager-app.vercel.app

# Browser settings for UI tests
browser = chrome
headless = true
implicit.wait = 10
explicit.wait = 15
```

Set `headless = false` if you want to see the browser during UI test execution.

---

## Project Structure

```
osmosai/
├── pom.xml                          # Maven build configuration & dependencies
├── manifest.json                    # Gauge project manifest (language: java)
│
├── env/                             # Gauge environment configurations
│   ├── default/                     #   Default environment properties
│   │   └── default.properties       #   Gauge runtime settings (reports, logs, specs dir)
│   ├── qa/                          #   QA environment overrides
│   └── firefox/                     #   Firefox-specific overrides
│
├── specs/                           # Gauge specification files (test scenarios)
│   ├── api_testing.spec             #   API test scenarios (login, get leads, create lead)
│   └── ui_testing.spec              #   UI test scenarios (login, create, verify)
│
├── src/
│   ├── main/java/com/osmosai/
│   │   ├── api/                     # === API AUTOMATION FRAMEWORK ===
│   │   │   ├── auth/                #   Authentication strategies
│   │   │   │   ├── AuthStrategy.java            # Strategy interface
│   │   │   │   ├── BearerTokenAuthStrategy.java # Bearer token implementation
│   │   │   │   └── NoAuthStrategy.java          # No-auth (for login endpoint)
│   │   │   ├── base/                #   Core API client infrastructure
│   │   │   │   ├── BaseApiClient.java           # HTTP methods (GET, POST, error handling)
│   │   │   │   ├── RequestSpecFactory.java      # Request specification builder
│   │   │   │   └── ResponseSpecFactory.java     # Response validation specs (200, 201, error)
│   │   │   ├── exceptions/          #   Custom exception hierarchy
│   │   │   │   ├── FrameworkException.java      # Base runtime exception
│   │   │   │   ├── ApiExecutionException.java   # API call failures
│   │   │   │   ├── AuthException.java           # Authentication failures
│   │   │   │   └── ConfigurationException.java  # Config loading failures
│   │   │   ├── factory/             #   Factory classes
│   │   │   │   ├── AuthStrategyFactory.java     # Creates auth strategies based on config
│   │   │   │   └── ServiceFactory.java          # Creates AuthService / LeadService instances
│   │   │   ├── hooks/               #   Gauge lifecycle hooks
│   │   │   │   └── BeforeScenarioHook.java      # Sets up RestAssured base URI
│   │   │   ├── modals/              #   Data models (request/response POJOs)
│   │   │   │   ├── request/
│   │   │   │   │   ├── LeadLoginRequest.java
│   │   │   │   │   └── LeadCreateRequest.java
│   │   │   │   ├── response/
│   │   │   │   │   ├── LoginResponse.java
│   │   │   │   │   ├── LeadCreateResponse.java
│   │   │   │   │   ├── LeadCreateApiResponse.java
│   │   │   │   │   ├── LeadGetResponse.java
│   │   │   │   │   └── LeadsGetApiResponse.java
│   │   │   │   └── queryparams/
│   │   │   │       └── LeadQueryParams.java
│   │   │   ├── services/            #   Service interfaces & implementations
│   │   │   │   ├── AuthService.java             # Login service interface
│   │   │   │   ├── LeadService.java             # Lead CRUD service interface
│   │   │   │   └── impl/
│   │   │   │       ├── AuthServiceImpl.java     # Login via POST /api/login
│   │   │   │       └── LeadServiceImpl.java     # Leads via GET/POST /api/leads
│   │   │   └── utils/
│   │   │       └── ConfigReader.java            # Environment-aware config loader
│   │   │
│   │   └── ui/                      # === UI AUTOMATION FRAMEWORK ===
│   │       ├── base/
│   │       │   └── BasePage.java                # Abstract base with wait/click/type helpers
│   │       ├── driver/
│   │       │   └── DriverManager.java           # ThreadLocal WebDriver lifecycle manager
│   │       ├── hooks/
│   │       │   ├── UIBeforeScenarioHook.java    # Launches browser before UI scenarios
│   │       │   └── UIAfterScenarioHook.java     # Quits browser & screenshots on failure
│   │       └── pages/               #   Page Object Model
│   │           ├── LoginPage.java               # Login form actions & validations
│   │           ├── DashboardPage.java           # Lead list, create button, navigation
│   │           └── LeadCreatePage.java          # Lead creation form & dropdowns
│   │
│   ├── main/resources/
│   │   └── env/qa/config.properties             # QA environment configuration
│   │
│   └── test/java/com/osmosai/
│       ├── api/                     # API test step definitions
│       │   ├── stepaction/
│       │   │   └── StepAction.java              # API business logic & assertions
│       │   └── stepimplementation/
│       │       └── StepImplementation.java      # Gauge @Step annotated methods for API
│       └── ui/                      # UI test step definitions
│           ├── stepaction/
│           │   └── StepAction.java              # UI business logic & assertions
│           └── stepimplementation/
│               └── StepImplementation.java      # Gauge @Step annotated methods for UI
│
├── reports/                         # Generated test reports (HTML)
├── logs/                            # Execution logs
└── libs/                            # Pre-packaged dependency JARs
```

---

## Configuration

### Environment Properties

| File | Purpose |
|------|---------|
| `env/default/default.properties` | Gauge runtime config (report dir, log dir, specs dir, etc.) |
| `env/qa/` | QA environment overrides |
| `env/firefox/` | Firefox browser overrides |
| `src/main/resources/env/qa/config.properties` | Application config (URLs, auth, browser settings) |

### Key Configuration Properties

```properties
# API
base.url = https://v0-lead-manager-app.vercel.app/api
auth.type = bearer

# UI
ui.base.url = https://v0-lead-manager-app.vercel.app
browser = chrome          # chrome | firefox
headless = true           # true = no visible browser window
implicit.wait = 10        # seconds
explicit.wait = 15        # seconds
```

---

## How to Execute Automated Tests

### Run All Tests

Runs both API and UI test specifications:

```bash
gauge run specs/
```

### Run API Tests Only

```bash
gauge run specs/api_testing.spec
```

### Run UI Tests Only

```bash
gauge run specs/ui_testing.spec
```

### Run a Specific Scenario by Line Number

```bash
gauge run specs/api_testing.spec:8
```

### Run with a Specific Environment

```bash
gauge run --env qa specs/api_testing.spec
```

### Run via Maven

```bash
# Compile and run all Gauge specs
mvn clean test

# Compile only (skip test execution)
mvn clean compile

# Skip Gauge execution during build
mvn clean install -DskipTests
```

### Run from IntelliJ IDEA

1. Install the **Gauge** plugin from `Settings → Plugins → Marketplace`.
2. Open any `.spec` file in the `specs/` folder.
3. Click the green **Run** icon next to a scenario heading or the spec title.
4. To run with a specific environment, edit the Run Configuration and add `--env qa` to the program arguments.

### Run with Tags

```bash
# Run only API-tagged scenarios
gauge run --tags "api" specs/

# Run only UI-tagged scenarios
gauge run --tags "ui" specs/
```

---

## Test Reports

After each run, Gauge automatically generates an **HTML report** at:

```
reports/html-report/index.html
```

Open this file in a browser to view:
- Pass/fail status per specification and scenario
- Step-level execution details
- Error messages and stack traces for failures
- Execution time per step and scenario

---

## Application Under Test

| Property | Value |
|----------|-------|
| **Application** | Lead Manager |
| **Base URL** | https://v0-lead-manager-app.vercel.app |
| **API Base URL** | https://v0-lead-manager-app.vercel.app/api |
| **Core Features** | User Login, Dashboard (list leads), Create Lead, Edit Lead, REST APIs |

### API Endpoints

| Endpoint | Method | Description | Auth Required |
|----------|--------|-------------|---------------|
| `/api/login` | POST | Authenticate user, receive JWT token | No |
| `/api/leads` | GET | Fetch leads (paginated) | Yes (Bearer Token) |
| `/api/leads` | POST | Create a new lead | Yes (Bearer Token) |

---

## Test Credentials

### Valid Credentials

| Role | Email | Password | Access Level | Token |
|------|-------|----------|-------------|-------|
| **Admin** | `admin@company.com` | `Admin@123` | Full (Create, Edit, Delete, View, Export) | `Bearer_ADMIN_TEST_TOKEN_12345` |
| **Manager** | `qa@company.com` | `password123` | Limited (Create, Edit, View, Export — No Delete) | `Bearer_MANAGER_TEST_TOKEN_12345` |
| **Viewer** | `tester@company.com` | `Test@456` | Read-only (View only) | `Bearer_VIEWER_TEST_TOKEN_12345` |

### Invalid Credentials (Negative Tests)

| Scenario | Email | Password |
|----------|-------|----------|
| Wrong Password | `admin@company.com` | `wrongpass` |
| Unregistered Email | `unknown@test.com` | `password123` |
| Invalid Email Format | `notanemail` | `password123` |
| Empty Fields | _(empty)_ | _(empty)_ |

---

## Troubleshooting

| Issue                          | Solution |
|--------------------------------|---------|
| `SLF4J: No providers found`    | Uncomment the `slf4j-simple` dependency in `pom.xml` |
| `Runner is not Alive` or  Build hangs at Gauge execution     | Use `mvn clean install -DskipTests` to skip, then run `gauge run` separately |
| Chrome version mismatch        | WebDriverManager auto-resolves; ensure Chrome is updated |
| `gauge_specs_dir` wrong        | Edit `env/default/default.properties` → set `gauge_specs_dir = specs` |

---

## License

This project is for internal testing purposes.

