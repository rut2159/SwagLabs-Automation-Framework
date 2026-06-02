# SwagLabs Automation Framework 🚀

A robust, enterprise-grade web UI automation framework built using Java and Selenium WebDriver. This framework is designed with scalability and maintainability in mind, implementing advanced software design patterns such as the **Page Object Model (POM)**, **PageFactory**, and **Data-Driven Testing (DDT)** to automate comprehensive end-to-end user journeys on the SwagLabs (SauceDemo) platform.

---

## 🌟 Key Features

- **Page Object Model (POM) Architecture:** Complete separation between test scripts and UI element locators to maximize code reusability and reduce maintenance overhead.
- **Dynamic Synchronization (`WebDriverWait`):** Implements explicit/fluent waits instead of brittle implicit pauses, ensuring highly stable execution and preventing flaky tests.
- **Data-Driven Testing (DDT):** Demonstrates powerful parameterization techniques using JUnit 5 `@ParameterizedTest` with diverse data injection strategies:
  - `@ValueSource` (Inline hardcoded metadata arrays)
  - `@CsvSource` (Inline comma-separated tabular values)
  - `@CsvFileSource` (Externalized dynamic data pulling via dedicated `.csv` sheets)
- **Robust Failure/Exception Handling:** Methods are wrapped inside safe validation structures with structured `try-catch` blocks to capture failures gracefully.
- **Advanced Dynamic Workflows:** Features randomized element-selection engines to test runtime durability against unpredictable UI scenarios (such as dynamic product catalog additions).
- **Browser Capability Modifications (`ChromeOptions`):** Custom-tailored browser configurations to bypass native application/browser-level popups (e.g., Google Chrome's password leak notifications) to secure continuous execution.

---

## 🛠️ Tech Stack & Dependencies

- **Programming Language:** Java 23
- **Automation Engine:** Selenium WebDriver (v4.21.0)
- **Testing Framework:** JUnit 5 (Jupiter Engine & Params v5.14.0)
- **Build Management:** Apache Maven
- **Boilerplate Reduction:** Project Lombok (`@Getter`)

---

## 📂 Project Structure

```text
src/
├── main/
│   └── java/
│       └── pages/
│           ├── LoginPage.java                # Handles authentication components
│           ├── ProductsPage.java             # Catalog navigation and dynamic product selection
│           ├── CartPage.java                 # Shopping cart validation and checkout gateways
│           ├── CheckoutInformationPage.java  # Shipping/Customer details form handling
│           ├── CheckoutOverviewPage.java     # Financial breakdown overview & finish triggers
│           └── CheckoutCompletePage.java     # Final confirmation page using PageFactory patterns
├── test/
│   └── java/
│       └── tests/
│           ├── BaseTest.java                # Environment setup, driver tuning & global hooks
│           ├── LoginTest.java               # Parameterized and matrix-driven login test suites
│           └── EndToEndOrderTest.java       # Comprehensive end-to-end workflow scenarios
└── test/resources/
    └── users.csv                             # Externalized CSV data repository for data-driven pipelines
🚦 Getting Started
Prerequisites
Ensure the following tools are installed on your environment:

Java JDK 17 or higher (Compiled using JDK 23)

Apache Maven

Google Chrome (Driver matching is handled dynamically via native Selenium Manager)

Installation
Clone this repository to your local machine:

Bash
git clone [https://github.com/YOUR_USERNAME/SwagLabs-Automation-Framework.git](https://github.com/YOUR_USERNAME/SwagLabs-Automation-Framework.git)
Step into the project directory:

Bash
cd SwagLabs-Automation-Framework
Executing Tests
To execute the entire automated testing test suite via terminal, run:

Bash
mvn test
To target and run a specific test class (e.g., the End-to-End order pipeline):

Bash
mvn -Dtest=EndToEndOrderTest test
🧪 Test Scenarios Covered
Robust Authentication Verification (LoginTest):

Validates happy-path entries for standard users.

Evaluates system error-boundaries against locked-out accounts using parameterized loops.

Parses complex text-based matrices dynamically straight out of externalized filesystem tables (.csv).

Full Purchasing Lifecycle Pipelines (EndToEndOrderTest):

Targeted Purchasing Flow: Finds specific stock items, validates cart insertions, populates shipping agreements, and submits orders.

Dynamic/Randomized Purchasing Flow: Exercises full-stack responsiveness by letting the framework algorithmically choose product variables on the fly, carrying them safely through checkout to final completion blocks.
