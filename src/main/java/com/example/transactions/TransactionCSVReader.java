package com.example.transactions;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public abstract class TransactionCSVReader {
    private TransactionCSVReader() { }

    public static List<Transaction> readTransactions(Path path) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            return readTransactions(reader);
        }
    }

    public static List<Transaction> readTransactions(BufferedReader reader) throws IOException {
        List<Transaction> transactions = new ArrayList<>();
        String header = reader.readLine();
        if (header == null || !header.replace("\uFEFF", "").trim().equals("id,date,amount,category,description")) {
            throw new IOException("Expected CSV header: id,date,amount,category,description");
        }
        String line;
        int number = 1;
        while ((line = reader.readLine()) != null) {
            number++;
            if (line.isBlank()) continue;
            try {
                List<String> fields = splitCSV(line);
                if (fields.size() != 5 || fields.get(0).isBlank() || fields.get(3).isBlank()) {
                    throw new IllegalArgumentException("Invalid fields");
                }
                transactions.add(Transaction.builder()
                        .id(fields.get(0).trim())
                        .date(LocalDate.parse(fields.get(1).trim()))
                        .amount(new BigDecimal(fields.get(2).trim()))
                        .category(fields.get(3).trim())
                        .description(fields.get(4).trim())
                        .build());
            } catch (RuntimeException e) {
                throw new IOException("Invalid CSV row " + number + ": " + line, e);
            }
        }
        return transactions;
    }

    // Supports quoted values, commas inside quotes and escaped double quotes.
    private static List<String> splitCSV(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean quoted = false;
        boolean closed = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (quoted) {
                if (c == '"') {
                    if (i + 1 < line.length() && line.charAt(i + 1) == '"') {
                        value.append('"');
                        i++;
                    } else {
                        quoted = false;
                        closed = true;
                    }
                } else value.append(c);
            } else if (c == ',') {
                fields.add(value.toString());
                value.setLength(0);
                closed = false;
            } else if (c == '"' && value.length() == 0 && !closed) {
                quoted = true;
            } else if (c == '"' || closed) {
                throw new IllegalArgumentException("Unexpected character in CSV field");
            } else value.append(c);
        }
        if (quoted) throw new IllegalArgumentException("Unclosed quote");
        fields.add(value.toString());
        return fields;
    }
}
