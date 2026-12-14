package com.example.transactions;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            List<Transaction> transactions;
            if (args.length > 0) {
                transactions = TransactionCSVReader.readTransactions(Path.of(args[0]));
            } else {
                try (InputStream input = Main.class.getResourceAsStream("/transactions.csv")) {
                    if (input == null) throw new IOException("transactions.csv not found");
                    try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
                        transactions = TransactionCSVReader.readTransactions(reader);
                    }
                }
            }
            if (args.length == 3) {
                transactions = TransactionAnalyzer.filterByDate(transactions,
                        LocalDate.parse(args[1]), LocalDate.parse(args[2]));
            } else if (args.length > 1) {
                throw new IllegalArgumentException("Usage: Main [csv-file [from-date to-date]]");
            }
            String report = TransactionReportGenerator.generateReport(transactions);
            System.out.println(report);
            TransactionReportGenerator.saveReport(report, Path.of("report.txt"));
            System.out.println("Report saved to report.txt");
        } catch (IOException | RuntimeException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}
