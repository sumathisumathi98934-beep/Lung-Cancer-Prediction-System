package com.example.demo.ml;

import java.io.*;
import java.util.*;

public class DataPreprocessing {

    public static void main(String[] args) {

        String inputFile = "dataset/lung_cancer.csv";
        String outputFile = "dataset/lung_cancer_cleaned.csv";

        Set<String> uniqueRows = new LinkedHashSet<>();

        int totalRows = 0;
        int duplicateRows = 0;

        try (
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))
        ) {

            // Read header
            String header = br.readLine();

            if (header == null) {
                System.out.println("Dataset is empty!");
                return;
            }

            String[] columns = header.split(",", -1);

            bw.write(header.trim());
            bw.newLine();

            int[] missingValues = new int[columns.length];

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                totalRows++;

                String[] values = line.split(",", -1);

                // Check missing values
                for (int i = 0; i < columns.length; i++) {

                    if (i >= values.length || values[i].trim().isEmpty()) {
                        missingValues[i]++;
                    }
                }

                // Remove unnecessary spaces
                String cleanedLine = line.trim();

                // Remove duplicate records
                if (uniqueRows.add(cleanedLine)) {

                    bw.write(cleanedLine);
                    bw.newLine();

                } else {

                    duplicateRows++;
                }
            }

            System.out.println("====== DATA CLEANING REPORT ======");

            System.out.println("Total Records: " + totalRows);

            System.out.println("\nMissing Values:");

            for (int i = 0; i < columns.length; i++) {

                System.out.println(
                    columns[i].trim() + " : " + missingValues[i]
                );
            }

            System.out.println("\nDuplicate Records: " + duplicateRows);

            System.out.println(
                "Cleaned Records: " + uniqueRows.size()
            );

            System.out.println("\nCleaned dataset saved successfully!");

            System.out.println("Output File: " + outputFile);

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}