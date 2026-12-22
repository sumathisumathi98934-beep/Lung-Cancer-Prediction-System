package com.example.demo.ml;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.LinkedHashSet;
import java.util.Set;

public class DataValueChecker {

    public static void main(String[] args) {

        String filePath = "dataset/lung_cancer_cleaned.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String header = br.readLine();
            String[] columns = header.split(",", -1);

            Set<String>[] uniqueValues = new LinkedHashSet[columns.length];

            for (int i = 0; i < columns.length; i++) {
                uniqueValues[i] = new LinkedHashSet<>();
            }

            String line;

            while ((line = br.readLine()) != null) {

                String[] values = line.split(",", -1);

                for (int i = 0; i < columns.length && i < values.length; i++) {
                    uniqueValues[i].add(values[i].trim());
                }
            }

            System.out.println("====== DATASET VALUE REPORT ======");

            for (int i = 0; i < columns.length; i++) {

                System.out.println("\n" + columns[i]);
                System.out.println("Values: " + uniqueValues[i]);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}