# PeoplePulse HR — Complete Java Automation Suite

## Included features
- Java 17 + Maven project
- Selenium WebDriver + TestNG + Page Object Model
- 10 UI scenarios for OrangeHRM (login positive/negative, required fields, dashboard, logout, PIM navigation/search/reset/add control, Leave navigation)
- 10 API scenarios for DummyJSON (GET collection, GET by ID, search, limit, data-driven lookup, 404, POST, PUT, DELETE, contract fields)
- ExtentReports HTML report and Surefire XML/text reports
- Failure screenshot attachment when the browser session is available
- JMeter load-test starter plan, payroll SQL checks, CSV test data
- GitHub Actions workflow, test plan, bug template and AI usage log

## Prerequisites
Install JDK 17+, Maven 3.9+, Chrome (or Firefox), VS Code Java Extension Pack, and internet access. Verify with `java -version` and `mvn -version`.

## Run from VS Code
1. Extract the ZIP and open the folder containing `pom.xml`.
2. Open Terminal in that folder.
3. Run API only: `mvn -Papi clean test`
4. Run UI only: `mvn -Pui clean test` (Chrome opens).
5. Run all: `mvn clean test`.
6. Run UI headless: `mvn -Pui -Dheadless=true clean test`.
7. Run Firefox: `mvn -Pui -Dbrowser=firefox clean test`.

## Reports
Open `reports/PeoplePulse-Report.html` after execution. Surefire reports are in `target/surefire-reports/`. The `clean` command deletes old build output before testing.

## Configuration
Copy `src/test/resources/config.properties.example` to `src/test/resources/config.properties` and set the demo password. The local config file is ignored by Git. Command-line system properties override the file. To run UI tests in GitHub Actions, add an `ORANGEHRM_PASSWORD` repository secret; the workflow skips UI tests if it is not configured.

## Other capstone assets
- `performance/PeoplePulse_Search_Load.jmx`: 25-user, 30-second ramp-up, five-loop search-load starter. Open with JMeter. Use only on a target for which you have permission; do not load-test public sandboxes without authorization.
- `database/schema.sql` and `database/payroll_reconciliation.sql`: example payroll schema and checks for arithmetic tolerance 0.01, duplicate employee keys, orphan records and >300% salary drift. These are supporting assets and are not automatically executed by Maven.
- `docs/TEST_PLAN.md`, `docs/BUG_REPORT_TEMPLATE.md`, `docs/AI_USAGE_LOG.md`.
