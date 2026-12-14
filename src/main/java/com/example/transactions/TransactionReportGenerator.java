package com.example.transactions;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

public abstract class TransactionReportGenerator {
    private TransactionReportGenerator() { }

    public static String generateReport(List<Transaction> transactions) {
        StringBuilder report = new StringBuilder("TRANSACTION REPORT\n");
        report.append("Transactions: ").append(transactions.size()).append('\n');
        report.append("Income: ").append(money(TransactionAnalyzer.calculateIncome(transactions))).append('\n');
        report.append("Expenses: ").append(money(TransactionAnalyzer.calculateExpenses(transactions))).append('\n');
        report.append("Balance: ").append(money(TransactionAnalyzer.calculateTotal(transactions))).append('\n');
        report.append("Average transaction: ").append(money(TransactionAnalyzer.calculateAverage(transactions))).append('\n');
        report.append("Largest expense: ").append(TransactionAnalyzer.findLargestExpense(transactions)
                .map(t -> money(t.getAmount().abs()) + " (" + t.getCategory() + ")").orElse("None")).append('\n');
        report.append("\nExpenses by category:\n");
        TransactionAnalyzer.expensesByCategory(transactions).forEach((category, amount) ->
                report.append(category).append(": ").append(money(amount)).append('\n'));
        report.append("\nBalance by month:\n");
        TransactionAnalyzer.balanceByMonth(transactions).forEach((month, amount) ->
                report.append(month).append(": ").append(money(amount)).append('\n'));
        return report.toString();
    }

    public static void saveReport(String report, Path path) throws IOException {
        Files.writeString(path, report, StandardCharsets.UTF_8);
    }

    private static String money(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP).toPlainString() + " UAH";
    }
}
