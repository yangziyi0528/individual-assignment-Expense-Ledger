# Assignment demonstration

Use an empty checkout directory on the laboratory machine. Check out the submission tag and run the build live with the installed JDK. The same command runs unit tests, the packaged CLI regression, JaCoCo, and PMD. Use a temporary ledger so the demonstration works independently of earlier runs.

| Time | Live activity |
| --- | --- |
| 0:00 to 1:00 | Show the submission tag, the protected main branch, and the feature PRs. |
| 1:00 to 4:00 | Run the clean Gradle build and show compilation, packaging, tests, and analysis in the console. |
| 4:00 to 7:00 | Add and query the sample expenses across separate JVM launches. Demonstrate the invalid amount and print its exit code. |
| 7:00 to 9:00 | Open the JUnit, JaCoCo, and PMD reports. Explain why packaged regression results and coverage of the test JVM measure different things. |
| 9:00 to 10:00 | Walk through the H2 storage and the maps used to order and total monthly expenses. |

## Windows rehearsal

```powershell
git clone https://github.com/yangziyi0528/individual-assignment-Expense-Ledger.git expense-ledger-demo
Set-Location expense-ledger-demo
git switch --detach ca1-submission
git log -1 --oneline
java -version
.\gradlew.bat --console=plain clean build
if ($LASTEXITCODE -ne 0) { throw "The build failed" }

$jar = 'build/libs/expense-ledger-0.1.0.jar'
$data = Join-Path ([System.IO.Path]::GetTempPath()) ('ledger-demo-' + [guid]::NewGuid())
java -jar $jar --data-dir $data add --date 2025-12-31 --category Food --amount 0.10
java -jar $jar --data-dir $data add --date 2026-01-01 --category FOOD --amount 0.20
java -jar $jar --data-dir $data add --date 2026-01-02 --category food --amount 0.30
java -jar $jar --data-dir $data list --month 2026-01 --category FOOD
java -jar $jar --data-dir $data summary
java -jar $jar --data-dir $data add --date 2026-01-03 --category Food --amount 1.001
"Rejected amount exit code: $LASTEXITCODE"
java -jar $jar --data-dir $data summary --month 2026-01
```

The all-month result shows December at CNY 0.10 followed by January at CNY 0.50. The rejected amount returns exit code 2. The second January summary still shows CNY 0.50. On Linux, run `./gradlew --console=plain clean build` and use a temporary directory created by `mktemp -d` in the same Java commands.

Open the JUnit report at `build/reports/tests/test/index.html`, the JaCoCo report at `build/reports/jacoco/test/html/index.html`, and the PMD reports at `build/reports/pmd/main.html` and `build/reports/pmd/test.html`. If the build fails, show the failing task and its diagnostics. Useful discussion points include why amounts use fixed-point representations, why filters bind values, and why the packaged regression starts several JVMs.
