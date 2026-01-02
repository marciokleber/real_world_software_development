package com.github.marciokleber;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class BankTransactionAnalyzer {
    private static final String RESOURCES ="bank-statement-analysis/src/main/resources/";

    public static void main (String[] args) throws IOException {

        final Path path = Paths.get(RESOURCES + "account_statements.csv");
        final List<String> lines = Files.readAllLines(path);

        double total = 0d;

        for(final String line: lines){
            final String[] columns = line.split(",");
            total += Double.parseDouble(columns[1]);
        }

        System.out.println("Total: " + total);

    }
}
