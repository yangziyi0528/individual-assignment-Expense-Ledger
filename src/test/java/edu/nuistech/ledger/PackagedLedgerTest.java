package edu.nuistech.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class PackagedLedgerTest {
    @TempDir
    Path workspace;

    @Test
    void preservesExactYearBoundaryTotalsAcrossProcesses() throws Exception {
        add("2025-12-31", "Food", "0.10");
        add("2026-01-01", "FOOD", "0.20");
        add("2026-01-02", "food", "0.30");
        add("2026-01-31", "Transport", "0.50");

        String allMonths = run(0, "summary");
        int december = allMonths.indexOf("2025-12 total: CNY 0.10");
        int january = allMonths.indexOf("2026-01 total: CNY 1.00");
        assertTrue(december >= 0 && january > december, allMonths);
        assertTrue(allMonths.contains("food: CNY 0.50"), allMonths);

        String filtered = run(0, "list", "--month", "2026-01", "--category", "FOOD");
        assertTrue(filtered.contains("2026-01-01\tfood\t0.20"), filtered);
        assertTrue(filtered.contains("2026-01-02\tfood\t0.30"), filtered);
        assertFalse(filtered.contains("2025-12-31"), filtered);
        assertFalse(filtered.contains("transport"), filtered);

        String rejected = run(2, "add", "--date", "2026-01-03", "--category", "Food", "--amount", "1.001");
        assertTrue(rejected.contains("at most two decimal places"), rejected);
        assertEquals(allMonths, run(0, "summary"));
    }

    private void add(String date, String category, String amount) throws Exception {
        assertTrue(run(0, "add", "--date", date, "--category", category, "--amount", amount)
                .contains("Expense recorded."));
    }

    private String run(int expectedStatus, String... arguments) throws Exception {
        Path bin = Path.of(System.getProperty("java.home"), "bin");
        Path java = Files.isRegularFile(bin.resolve("java")) ? bin.resolve("java") : bin.resolve("java.exe");
        Path output = workspace.resolve("command.log");
        var command = new ArrayList<>(List.of(java.toString(), "-jar", System.getProperty("ledger.test.jar"),
                "--data-dir", workspace.resolve("ledger with spaces").toString()));
        command.addAll(List.of(arguments));

        Process process = new ProcessBuilder(command).redirectErrorStream(true).redirectOutput(output.toFile()).start();
        if (!process.waitFor(30, TimeUnit.SECONDS)) {
            process.destroyForcibly();
            throw new AssertionError("Packaged CLI timed out: " + List.of(arguments));
        }
        String transcript = Files.readString(output);
        assertEquals(expectedStatus, process.exitValue(), transcript);
        return transcript;
    }
}
