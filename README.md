# NopCommerce QA Automation - Debugger Branch 🛑

**Note:** This branch is specifically configured for rapid local development and debugging. It assumes an existing Chrome instance is open and listening on a debugging port.

## 🛠️ Tech Stack
* **Language:** Java 11+
* **Framework:** Selenium WebDriver 4 & TestNG
* **Build Tool:** Maven

## ⚙️ How to Start the Debugger Mode
Because this branch is made to skip the cloudflare verification so that standard browser initialization is neglected you must start Chrome via the command line before running the tests.

1. Close all currently open Google Chrome windows.
2. Open your terminal/command prompt and start Chrome with debugging enabled:
    * **Windows:** `chrome.exe --remote-debugging-port=9222 --user-data-dir="C:\selenium\ChromeProfile"`
    * **Mac:** `/Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome --remote-debugging-port=9222 --user-data-dir="~/ChromeProfile"`
3. Keep that Chrome window open.

## ▶️ Running Tests
Once the debug browser is running, you can rapidly run individual tests or the entire suite from your IDE:
1. Open any test class (e.g., `TC_CART_01.java`) or `testng.xml`.
2. Right-click and hit **Run**.
3. The framework will instantly attach to your open Chrome window without booting a new instance.

## 📁 Project Structure Highlights
* `BaseTest.java` is configured to connect to `127.0.0.1:9222` and deliberately omits `driver.quit()` to keep the browser alive for the next run.
* `src/test/java/Tests` contains fully independent TestNG test cases. Due to the JIT data creation strategy, you can run any test in complete isolation without running the full suite first.