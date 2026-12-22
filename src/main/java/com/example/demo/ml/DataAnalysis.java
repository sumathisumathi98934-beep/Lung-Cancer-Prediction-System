package com.example.demo.ml;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class DataAnalysis {

    public static void main(String[] args) {

        String filePath = "dataset/lung_cancer_cleaned.csv";

        int totalPatients = 0;
        int totalAge = 0;

        int male = 0;
        int female = 0;

        int smokers = 0;
        int nonSmokers = 0;

        Map<String, Integer> riskLevels = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String header = br.readLine();

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length < 26) {
                    continue;
                }

                totalPatients++;

                // Calculate average age
                totalAge += Integer.parseInt(data[2].trim());

                // Gender analysis
                String gender = data[3].trim();

                if (gender.equals("1")) {
                    male++;
                } else if (gender.equals("2")) {
                    female++;
                }

                // Smoking analysis
                String smoking = data[12].trim();

                if (smoking.equals("1")) {
                    smokers++;
                } else if (smoking.equals("0")) {
                    nonSmokers++;
                }

                // Risk level analysis
                String level = data[25].trim();

                riskLevels.put(
                    level,
                    riskLevels.getOrDefault(level, 0) + 1
                );
            }

            System.out.println("====== DATA ANALYSIS REPORT ======");

            System.out.println("Total Patients: " + totalPatients);

            if (totalPatients > 0) {
                System.out.println(
                    "Average Age: " + (double) totalAge / totalPatients
                );
            }

            System.out.println("\nGender Distribution:");
            System.out.println("Male: " + male);
            System.out.println("Female: " + female);

            System.out.println("\nSmoking Distribution:");
            System.out.println("Smokers: " + smokers);
            System.out.println("Non-Smokers: " + nonSmokers);

            System.out.println("\nRisk Level Distribution:");

            for (Map.Entry<String, Integer> entry : riskLevels.entrySet()) {
                System.out.println(
                    entry.getKey() + ": " + entry.getValue()
                );
            }

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}