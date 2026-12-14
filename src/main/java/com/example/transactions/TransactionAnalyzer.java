package com.example.transactions;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {
    private TransactionAnalyzer() { }

    public static BigDecimal calculateTotal(List<Transaction> transactions) {
        return transactions.stream().map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public static BigDecimal calculateIncome(List<Transaction> transactions) {
        return calculateTotal(transactions.stream()
                .filter(t -> t.getAmount().signum() > 0).toList());
    }

    public static BigDecimal calculateExpenses(List<Transaction> transactions) {
        return calculateTotal(transactions.stream()
                .filter(t -> t.getAmount().signum() < 0).toList()).abs();
    }

    public static BigDecimal calculateAverage(List<Transaction> transactions) {
        return transactions.isEmpty() ? BigDecimal.ZERO : calculateTotal(transactions)
                .divide(BigDecimal.valueOf(transactions.size()), 2, RoundingMode.HALF_UP);
    }

    public static Optional<Transaction> findLargestExpense(List<Transaction> transactions) {
        return transactions.stream().filter(t -> t.getAmount().signum() < 0)
                .min(Comparator.comparing(Transaction::getAmount));
    }

    public static Map<String, BigDecimal> expensesByCategory(List<Transaction> transactions) {
        return transactions.stream().filter(t -> t.getAmount().signum() < 0)
                .collect(Collectors.groupingBy(Transaction::getCategory, TreeMap::new,
                        Collectors.reducing(BigDecimal.ZERO,
                                t -> t.getAmount().abs(), BigDecimal::add)));
    }

    public static List<Transaction> filterByDate(List<Transaction> transactions, LocalDate from, LocalDate to) {
        if (from.isAfter(to)) throw new IllegalArgumentException("Invalid date range");
        return transactions.stream().filter(t -> !t.getDate().isBefore(from)
                && !t.getDate().isAfter(to)).toList();
    }

    public static Map<YearMonth, BigDecimal> balanceByMonth(List<Transaction> transactions) {
        return transactions.stream().collect(Collectors.groupingBy(t -> YearMonth.from(t.getDate()),
                TreeMap::new, Collectors.reducing(BigDecimal.ZERO, Transaction::getAmount, BigDecimal::add)));
    }
}
