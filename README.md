# NopCommerce QA Automation Task

This repository contains a robust UI automation framework built for the `demo.nopcommerce.com` technical assessment.
## Important Note:
If running this suite with the cloudflare still working it will probably fails due to verification failure.
## 🛠️ Tech Stack
* **Language:** Java 11+
* **Framework:** Selenium WebDriver 4 & TestNG
* **Build Tool:** Maven
* **Design Pattern:** Page Object Model (POM)

## 📁 Project Structure
The framework is strictly structured to separate test logic, page locators, and configuration data:
* `src/test/java/BaseTest`: Contains WebDriver initialization, browser teardown, and shared pre-test conditions.
* `src/test/java/Pages`: Contains all POM classes encapsulating UI locators and page-specific actions.
* `src/test/java/Tests`: Contains 100% independent TestNG test cases organized by feature.
* `src/test/java/Utils`: Contains the `ConfigReader` utility for reading externalized properties.
* `src/test/java/Listeners`: Contains `TestListener` to capture screenshots on test failure.
* `src/test/resources/config.properties`: Externalized configuration file storing base URLs and test data.
* `testng.xml`: The suite runner that executes all tests in the requested sequence.
## 🚀 Key Features
* **Test Independence:** Tests utilize Just-In-Time (JIT) data creation (e.g., registering a fresh user directly within the setup steps of login/cart tests) to ensure zero inter-dependency and resilience against database resets.
* **Explicit Waits:** Absolutely no `Thread.sleep()` is used. The framework strictly utilizes `WebDriverWait`.
* **Screenshot on Failure:** A custom TestNG listener automatically captures and saves screenshots to the `/screenshots` directory if a test fails.
## ⚙️ Prerequisites
1. **Java Development Kit (JDK) 11** or higher.
2. **Maven** installed and added to your system PATH.
3. **Google Chrome** browser installed.

## ▶️ How to Run
To execute the entire suite from the command line, navigate to the project root directory and run:
`mvn clean test`

Alternatively, you can run the `testng.xml` file directly from your IDE.