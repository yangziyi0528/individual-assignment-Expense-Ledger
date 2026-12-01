# Expense Ledger Individual Assignment

Yang Ziyi | 202583930026 | Software Development Tools

## Application and design

Expense Ledger records expenses, filters existing entries, and reports monthly and category totals in CNY. The instructor allowed a choice of language, so I used Java and Spring Boot. Picocli handles arguments and help. H2 stores expenses on disk across separate JVM launches.

The application uses BigDecimal and DECIMAL(12, 2) to preserve cents. A TreeMap orders groups by YearMonth. Each month uses a HashMap to aggregate normalized categories. Date filters use inclusive month boundaries, and SQL parameters bind dates and categories. Exit status 0 indicates success, 2 indicates invalid input, and 1 indicates a storage or application error.

## Build and verification

Use Java 17 and the Gradle Wrapper. The lockfile pins the resolved dependencies. Run the full clean build on Linux or Windows. It packages the JAR and runs JUnit, JaCoCo, and PMD. The packaged test launches separate processes and verifies persisted December and January totals, combined filters, and the result after a rejected amount. The in-process tests cover validation, storage and command handling. There are no PMD suppressions.

## Development workflow

The development workflow covers Gradle setup, the domain model, H2 persistence, command-line packaging, and assignment delivery. The feature commits are associated with their corresponding pull requests. GitHub Actions runs Java 17 builds on Linux and Windows. The protected main branch requires pull requests and applies its rules to administrators.

## Demonstration and submission

Use the [submission tag](https://github.com/yangziyi0528/individual-assignment-Expense-Ledger/tree/ca1-submission) to check out the assignment. The [command-line rehearsal](demonstration.md) records and filters sample expenses and locates the test, coverage, and static-analysis reports. The [experiment report (PDF)](Expense-Ledger-Report.pdf) lists the application verification commit and includes the results.

## References

See the [README](../README.md#references) for the tool documentation. The [experiment report](Expense-Ledger-Report.pdf) includes the assistance disclosure on its final page.
