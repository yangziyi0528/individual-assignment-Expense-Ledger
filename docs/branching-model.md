# Branching model

Start each logical change on a feature branch from the protected main branch. Review the local diff and test the change before pushing. Open a pull request for the single feature commit, wait for both verification jobs, and integrate the reviewed SHA. A GitHub administrator temporarily permits the reviewed fast-forward and immediately restores enforcement for administrators. Force pushes and branch deletion are disabled after setup.

| Stage | Feature branch | Validation |
| --- | --- | --- |
| Build | feature/cross-platform-build | Gradle Wrapper and quality tasks on Linux and Windows |
| Domain | feature/domain-model | Validation, category aggregation, and chronological totals |
| Persistence | feature/h2-persistence | H2 storage, date boundaries, and filtered reads |
| CLI | feature/spring-boot-cli | Full Gradle build and executable JAR regression |
| Delivery | feature/assignment-delivery | README, project record, ten-minute demonstration, and report source |

Run the test and PMD tasks before the application entry point exists. Use the full clean build from the CLI stage. Tag the reviewed main tip and build it again from a separate checkout. Keep build outputs, local ledgers, captured screenshots, and credentials outside Git.
