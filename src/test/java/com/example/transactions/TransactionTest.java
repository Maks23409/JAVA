package com.example.transactions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.*;
import java.math.BigDecimal;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {
    private List<Transaction> sample() throws IOException {
        return TransactionCSVReader.readTransactions(new BufferedReader(new StringReader("""
                id,date,amount,category,description
                1,2026-11-01,1000,Salary,Salary
                2,2026-11-02,-200,Food,"Lunch, dinner"
                3,2026-12-01,-100,Food,Food
                """)));
    }

    @Test void readsCSV() throws IOException {
        var data = sample();
        assertEquals(3, data.size());
        assertEquals("Lunch, dinner", data.get(1).getDescription());
    }

    @Test void calculatesTotals() throws IOException {
        var data = sample();
        assertEquals(new BigDecimal("1000"), TransactionAnalyzer.calculateIncome(data));
        assertEquals(new BigDecimal("300"), TransactionAnalyzer.calculateExpenses(data));
        assertEquals(new BigDecimal("700"), TransactionAnalyzer.calculateTotal(data));
        assertEquals(new BigDecimal("233.33"), TransactionAnalyzer.calculateAverage(data));
        assertEquals("2", TransactionAnalyzer.findLargestExpense(data).orElseThrow().getId());
    }

    @Test void groupsAndFilters() throws IOException {
        var data = sample();
        assertEquals(new BigDecimal("300"), TransactionAnalyzer.expensesByCategory(data).get("Food"));
        assertEquals(new BigDecimal("800"), TransactionAnalyzer.balanceByMonth(data).get(YearMonth.of(2026, 11)));
        assertEquals(2, TransactionAnalyzer.filterByDate(data, LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 2)).size());
    }

    @Test void rejectsInvalidCSV() {
        var reader = new BufferedReader(new StringReader("id,date,amount,category,description\n1,invalid,100,Food,Test"));
        assertThrows(IOException.class, () -> TransactionCSVReader.readTransactions(reader));
    }

    @Test void handlesEmptyList() {
        assertEquals(BigDecimal.ZERO, TransactionAnalyzer.calculateAverage(List.of()));
        assertTrue(TransactionAnalyzer.findLargestExpense(List.of()).isEmpty());
    }

    @Test void writesReport(@TempDir Path folder) throws IOException {
        String report = TransactionReportGenerator.generateReport(sample());
        Path path = folder.resolve("report.txt");
        TransactionReportGenerator.saveReport(report, path);
        assertEquals(report, Files.readString(path));
        assertTrue(report.contains("Balance: 700.00 UAH"));
    }
}
