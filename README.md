## QA Automation Skeleton (Cucumber + Selenium)

This project is a minimal test automation setup that:

- Uses **Java 8**, **Maven**, **Selenium WebDriver**, **WebDriverManager**, **Cucumber JVM**, and **JUnit 4**
- Follows your **layered architecture** guidelines (`utilities`, `hooks`, `stepDefinitions`, `features`)
- Currently contains a single Cucumber scenario that opens `https://www.google.com` in a **headless Chrome** browser.

### Structure

```text
src/
  test/
    java/
      hooks/               # Setup/teardown logic (Cucumber hooks)
        Hooks.java
      utilities/           # Shared helpers (WebDriver setup)
        DriverManager.java
      stepDefinitions/     # Cucumber step definitions
        GoogleSteps.java
      runners/             # Cucumber JUnit runner
        RunCucumberTest.java
    resources/
      features/            # Gherkin feature files
        google_home.feature
```

### How to Run

1. Ensure you have **Java 8 (1.8)** and **Maven** installed and available on your PATH (`java -version` should show 1.8, which you already have).
2. From the project root (`QA_AUTOMATION`), run:

```bash
mvn clean test
```

This will:
- Download dependencies
- Start a **headless Chrome** browser (via `Hooks` + `DriverManager`)
- Execute the Cucumber feature `google_home.feature`
- Open `https://www.google.com` and verify the page title contains `"Google"`
- Generate a basic HTML Cucumber report at `target/cucumber-report.html`.

