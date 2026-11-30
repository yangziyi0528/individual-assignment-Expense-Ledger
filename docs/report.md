# Expense Ledger Individual Assignment

Yang Ziyi | 202583930026 | Software Development Tools

## Application and design

Expense Ledger records expenses, filters existing entries, and reports monthly and category totals in CNY. The instructor allowed a choice of language, so I used Java and Spring Boot. Picocli handles arguments and help. H2 stores expenses on disk across separate JVM launches.

The application uses BigDecimal and DECIMAL(12, 2) to preserve cents. A TreeMap orders groups by YearMonth. Each month uses a HashMap to aggregate normalized categories. Date filters use inclusive month boundaries, and SQL parameters bind dates and categories. Exit status 0 indicates success, 2 indicates invalid input, and 1 indicates a storage or application error.

## Build and verification

Use Java 17 and the Gradle Wrapper. The lockfile pins the resolved dependencies. Run the full clean build on Linux or Windows. It packages the JAR and runs JUnit, JaCoCo, and PMD. The new packaged test launches separate processes and verifies persisted December and January totals, combined filters, and the result after a rejected amount. The earlier in-process tests cover validation, storage and command handling. There are no PMD suppressions.

## Development workflow

The revised repository starts with an empty bootstrap and integrates the existing source through five pull requests. The stages are Gradle setup, domain model, H2 persistence, command-line packaging, and assignment delivery. Each PR contains one development commit. Verification runs on Java 17 for Linux and Windows before each integration. The protected main branch is checked after every fast-forward. The timestamps show when the source was integrated into this repository.

## Demonstration and submission

Follow the [ten-minute demonstration plan](demonstration.md). Run the build live, record and filter sample data, then show the test, coverage, and static-analysis reports. Use the [submission tag](https://github.com/yangziyi0528/individual-assignment-Expense-Ledger/tree/ca1-submission) for the laboratory checkout. The exported report includes the exact commit and results.

## References and assistance

See the [README](../README.md#references) for the tool documentation. Codex assisted with implementation, Git and build verification, the packaged regression, and this report. The Git metadata records the account used to create the commits.
