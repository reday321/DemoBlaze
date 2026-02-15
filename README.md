# DemoBlaze Test Automation Framework

![Selenium](https://img.shields.io/badge/Selenium-4.39.0-43B02A?logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-DC382D)
![Gradle](https://img.shields.io/badge/Gradle-Kotlin_DSL-02303A?logo=gradle&logoColor=white)
![Allure](https://img.shields.io/badge/Allure-2.27.0-FF6600)
![Java](https://img.shields.io/badge/Java-17+-ED8B00?logo=openjdk&logoColor=white)

An end-to-end **Selenium WebDriver** test automation framework for the [DemoBlaze](https://www.demoblaze.com/) e-commerce web application. Built using the **Page Object Model (POM)** design pattern with **TestNG**, **Allure Reports**, and **Gradle (Kotlin DSL)**.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Running Tests](#running-tests)
- [Test Reports](#test-reports)
- [Test Coverage](#test-coverage)

---

## Features

- **Page Object Model** — Clean separation between test logic and page-level interactions
- **Thread-Safe WebDriver** — `ThreadLocal`-based driver management supporting parallel execution
- **Allure Reporting** — Interactive HTML reports with detailed step-level information
- **Structured Logging** — Centralized logging via Apache Log4j2
- **Automatic Driver Management** — Browser drivers handled automatically by WebDriverManager
- **Explicit Wait Utilities** — Custom wait helpers for stable, flake-resistant test execution
- **Configurable Test Suite** — TestNG XML-based suite with parameterized browser support
- **Custom Test Listener** — Automated lifecycle event logging for debugging and traceability

---

## Tech Stack

| Component           | Technology                |
|---------------------|---------------------------|
| Language            | Java 17+                  |
| Build Tool          | Gradle (Kotlin DSL)       |
| Test Framework      | TestNG 7.10.2             |
| Browser Automation  | Selenium WebDriver 4.39.0 |
| Driver Management   | WebDriverManager 5.9.2    |
| Reporting           | Allure Reports 2.27.0     |
| Logging             | Apache Log4j2 2.23.1      |

---

## Project Structure

```
DemoBlaze/
├── build.gradle.kts                          # Build configuration and dependencies
├── settings.gradle.kts                       # Gradle project settings
├── gradlew / gradlew.bat                     # Gradle wrapper scripts
├── src/
│   ├── main/java/com/demoblaze/
│   │   ├── base/
│   │   │   ├── BaseTest.java                 # Base test class (setup / teardown)
│   │   │   └── DriverFactory.java            # Thread-safe WebDriver factory
│   │   ├── listeners/
│   │   │   └── TestListener.java             # TestNG lifecycle listener
│   │   ├── pages/
│   │   │   ├── CartPage.java
│   │   │   ├── HomePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── ProductPage.java
│   │   │   └── SignupPage.java
│   │   └── utils/
│   │       ├── TestDataUtil.java             # Test data helpers
│   │       └── WaitUtils.java                # Explicit wait utilities
│   ├── main/resources/
│   │   └── log4j2.xml                        # Logging configuration
│   └── test/
│       ├── java/com/demoblaze/tests/
│       │   ├── CartTests.java
│       │   ├── LoginTests.java
│       │   ├── OrderTests.java
│       │   ├── ProductTests.java
│       │   ├── SignupTests.java
│       │   └── UIBehaviorTests.java
│       └── resources/
│           └── testng.xml                    # TestNG suite configuration
└── README.md
```

---

## Prerequisites

| Requirement       | Version        |
|-------------------|----------------|
| Java JDK          | 17 or higher   |
| Google Chrome     | Latest stable  |
| Git               | 2.x+           |

> Gradle wrapper is included in the repository — no separate Gradle installation is required.
> ChromeDriver is managed automatically by WebDriverManager at runtime.

---

## Getting Started

**1. Clone the repository**

```bash
git clone https://github.com/reday321/DemoBlaze.git
cd DemoBlaze
```

**2. Verify Java installation**

```bash
java -version
```

**3. Make the Gradle wrapper executable (Linux / macOS)**

```bash
chmod +x gradlew
```

---

## Running Tests

**Run the full regression suite**

```bash
./gradlew test
```

**Run on Windows**

```cmd
gradlew.bat test
```

**Run a specific test class**

```bash
./gradlew test --tests "com.demoblaze.tests.LoginTests"
```

**Clean build and run**

```bash
./gradlew clean test
```

---

## Test Reports

### Allure Report

```bash
./gradlew allureReport
./gradlew allureServe
```

The report opens automatically in the default browser with execution details, step breakdowns, and history.

### TestNG Default Report

After test execution, the standard TestNG HTML report is available at:

```
build/reports/tests/test/index.html
```

---

## Test Coverage

| Suite               | Scope                                           |
|---------------------|--------------------------------------------------|
| `SignupTests`       | User registration — valid and invalid inputs     |
| `LoginTests`        | Authentication — valid, invalid, and empty fields|
| `ProductTests`      | Product browsing and category filtering          |
| `CartTests`         | Add and remove products from the shopping cart   |
| `OrderTests`        | End-to-end order placement flow                  |
| `UIBehaviorTests`   | UI element interactions and behavior validation  |
