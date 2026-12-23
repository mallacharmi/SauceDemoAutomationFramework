# SauceDemo Automation Testing Framework

## Overview

A Selenium-based Test Automation Framework developed using Java, Selenium WebDriver, TestNG and Maven to automate the SauceDemo e-commerce web application.

This project demonstrates practical automation testing skills, including UI testing, data-driven testing, cross-browser testing, Page Object Model (POM), reporting and failure screenshot capture.

**Application Under Test:** https://www.saucedemo.com/

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Selenium WebDriver 4.39.0 | Browser Automation |
| TestNG 7.11.0 | Test Execution Framework |
| Maven | Build and Dependency Management |
| IntelliJ IDEA | IDE |
| Chrome | Browser Testing |
| Microsoft Edge | Cross-Browser Testing |
| ExtentReports 5.1.2 | HTML Test Reporting |
| Git & GitHub | Version Control |

## Project Features

- Automated login functionality testing.
- Valid and invalid login scenarios.
- Empty username and password validation.
- Data-driven testing using TestNG DataProvider.
- CSV-based test data handling.
- Product listing and product verification.
- Add-to-cart and remove-from-cart functionality.
- Checkout and order placement validation.
- Page Object Model (POM) implementation.
- TestNG annotations, assertions and groups.
- TestNG XML suite configuration.
- TestNG listeners for test execution monitoring.
- Automatic screenshot capture on test failures.
- ExtentReports HTML reporting.
- Cross-browser execution using Chrome and Microsoft Edge.

## Project Structure

```text
SauceDemoAutomationFramework
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.saucedemo
│   │           └── pages
│   │
│   └── test
│       ├── java
│       │   └── com.saucedemo
│       │       ├── tests
│       │       │   ├── LoginTest.java
│       │       │   ├── DataDrivenLoginTest.java
│       │       │   ├── ProductTest.java
│       │       │   ├── CartTest.java
│       │       │   ├── CheckoutTest.java
│       │       │   └── TestListener.java
│       │       │
│       │       └── utils
│       │           └── ScreenshotUtils.java
│       │
│       └── resources
│           └── testdata
│
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

*Note: The structure above represents the main framework components. Update it if your actual package or file names differ.*

## Prerequisites

Before running this project, ensure the following are installed:

- Java JDK 17
- IntelliJ IDEA
- Maven
- Google Chrome
- Microsoft Edge
- Git

## Installation and Setup

**1. Clone the repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**2. Navigate to the project directory**

```bash
cd SauceDemoAutomationFramework
```

**3. Verify Java installation**

```bash
java -version
```

**4. Install Maven dependencies**

```bash
mvn clean install
```

## Running the Automation Tests

**Option 1: Using IntelliJ IDEA**

1. Open the project in IntelliJ IDEA.
2. Navigate to `testng.xml`.
3. Right-click the file.
4. Select Run.

**Option 2: Using Maven**

```bash
mvn test
```

This command can be used when the Maven Surefire configuration is set up to execute the TestNG suite.

## Cross-Browser Testing

The framework supports execution in Google Chrome and Microsoft Edge.

Browser selection is configured through `testng.xml`.

**Chrome execution:**

```xml
<parameter name="browser" value="chrome"/>
```

**Edge execution:**

```xml
<parameter name="browser" value="edge"/>
```

## Reporting and Screenshots

**ExtentReports**

The framework integrates ExtentReports to generate HTML test execution reports.

The reports provide information about test execution status, including passed and failed test cases.

**Screenshot Capture**

Screenshots are captured when test cases fail using a custom Screenshot Utility and TestNG Listener.

## Application Test Scenarios

| Module | Test Scenarios |
|---|---|
| Login | Valid login |
| Login | Invalid username |
| Login | Invalid password |
| Login | Empty credentials |
| Products | Product verification |
| Cart | Add and remove products |
| Checkout | Order summary verification |
| Checkout | Successful order placement |

## Learning Outcomes

Through this project, I gained practical experience in:

- Java programming for automation testing.
- Selenium WebDriver automation.
- TestNG test management.
- Maven project management.
- Page Object Model framework design.
- Data-driven automation.
- Cross-browser testing.
- Test reporting and screenshot capture.
- Git and GitHub version control.

## Future Enhancements

- Jenkins Continuous Integration (CI).
- Automated execution through CI pipelines.
- Further framework enhancements and test coverage.

## Author

**Charmi**

Automation Testing | Java | Selenium WebDriver | TestNG | Maven

---

*This project is developed for hands-on learning and practical demonstration of automation testing concepts.*