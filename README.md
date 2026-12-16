# AutomFrame

[![Tests](https://github.com/Hugoch77/AutomationFrameworkJavaTestNG/actions/workflows/test.yml/badge.svg)](https://github.com/Hugoch77/AutomationFrameworkJavaTestNG/actions/workflows/test.yml)

UI and API test automation framework in Java, built to practice QA automation best practices.

- **UI under test:** [SauceDemo](https://www.saucedemo.com/)
- **API under test:** [Restful-booker](https://restful-booker.herokuapp.com/)
- **Stack:** Java 21, Maven, Selenium 4, TestNG, RestAssured, Allure 3, Log4j2, Docker (Selenium Grid), GitHub Actions
- **Latest Allure report:** https://hugoch77.github.io/AutomationFrameworkJavaTestNG/

## Features

- Page Object Model with a fluent API and explicit waits (no `Thread.sleep` or implicit waits).
- One `WebDriver` per thread with `ThreadLocal`: parallel execution of test methods and DataProvider rows.
- Chrome, Firefox and Edge, locally or on Selenium Grid (`RemoteWebDriver`).
- API layer with RestAssured: one client per resource, records as models, and a Test Data Builder.
- JSON test data with `@DataProvider`.
- Retry of failed tests (`IRetryAnalyzer` applied through an `IAnnotationTransformer`).
- Screenshot on failure, attached to the Allure report together with the steps (`@Step`).
- Configuration in `config.properties`, overridable with `-D`.
- CI on GitHub Actions, with the report published to GitHub Pages.

## Requirements

- JDK 21 (Temurin)
- Maven 3.9+
- Google Chrome, Firefox or Edge installed (for local runs)
- Docker (only for Selenium Grid)

## Project structure

```
src/main/java/com/hugo/framework/
├── api/          # API clients (RestAssured)
│   └── models/   # JSON models (records)
├── config/       # Configuration reader (config.properties and -D)
├── driver/       # WebDriver creation and lifecycle (local and remote)
├── pages/        # Page Objects
└── utils/        # Shared utilities (JSON, screenshots)
src/main/resources/          # config.properties and log4j2.xml
src/test/java/com/hugo/framework/
├── base/         # Base class for UI tests (setup/teardown)
├── data/         # Test data models and builders
├── listeners/    # TestNG listeners (logging, screenshots, retries)
└── tests/        # UI and API tests
src/test/resources/
├── suites/       # TestNG suites (smoke.xml, regression.xml)
└── testdata/     # JSON test data
.github/workflows/  # CI pipeline
docker-compose.yml  # Selenium Grid (hub + Chrome, Firefox, Edge)
```

## Configuration

Default values live in `src/main/resources/config.properties`. Any key can be overridden with `-D<key>=<value>`.

| Key | Default | Description |
|---|---|---|
| `browser` | `chrome` | `chrome`, `firefox` or `edge` |
| `headless` | `false` | Run the browser without a window |
| `remote` | `false` | Run on Selenium Grid |
| `grid.url` | `http://localhost:4444` | Grid hub address |
| `base.url` | `https://www.saucedemo.com/` | UI application URL |
| `api.base.url` | `https://restful-booker.herokuapp.com` | API base URL |
| `explicit.wait.seconds` | `10` | Maximum time for explicit waits |
| `retry.count` | `1` | Retries for a failed test |

Maven/TestNG run options:

| Property | Default | Description |
|---|---|---|
| `suite` | `regression` | Suite to run: `regression` or `smoke` |
| `threadCount` | `3` (set in the suite) | Threads for test methods |

## Commands

```bash
# Compile the project
mvn clean compile

# Run the regression suite (default)
mvn clean test

# Run the smoke suite headless
mvn clean test -Dsuite=smoke -Dheadless=true

# Choose the browser and the number of threads
mvn clean test -Dbrowser=firefox -DthreadCount=2
```

### Selenium Grid

```bash
# Start the Grid (hub + Chrome, Firefox and Edge nodes)
docker compose up -d

# Run the tests on the Grid
mvn clean test -Dremote=true -Dbrowser=chrome

# Stop the Grid
docker compose down
```

- Grid console: http://localhost:4444/ui
- Chrome node desktop (noVNC): http://localhost:7900 (password: `secret`)

### Allure report

```bash
# Generate the report in target/site/allure-maven-plugin
mvn allure:report

# Generate the report and open it in the browser
mvn allure:serve
```

Results are written to `target/allure-results`, failure screenshots to `target/screenshots` and logs to `target/logs/automation.log`.

## CI/CD

The `.github/workflows/test.yml` workflow runs on every push and pull request to `master`, and manually from the Actions tab:

1. Runs the regression suite headless on `ubuntu-latest`.
2. Uploads `allure-results`, screenshots and logs as an artifact, even when tests fail.
3. On pushes to `master`, generates the Allure report and publishes it to [GitHub Pages](https://hugoch77.github.io/AutomationFrameworkJavaTestNG/).
