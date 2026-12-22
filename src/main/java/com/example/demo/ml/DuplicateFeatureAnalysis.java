package com.example.demo.ml;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.CSVLoader;

public class DuplicateFeatureAnalysis {

    public static void main(String[] args) {

        try {

            CSVLoader loader = new CSVLoader();
            loader.setSource(
                    new File("dataset/lung_cancer_cleaned.csv"));

            Instances data = loader.getDataSet();

            // Remove Index and Patient ID
            data.deleteAttributeAt(1);
            data.deleteAttributeAt(0);

            data.setClassIndex(data.numAttributes() - 1);

            Map<String, Integer> combinationCounts = new HashMap<>();
            Map<String, Map<String, Integer>> labelCounts = new HashMap<>();

            int duplicateRows = 0;

            for (int i = 0; i < data.numInstances(); i++) {

                Instance instance = data.instance(i);

                StringBuilder keyBuilder = new StringBuilder();

                // Build a key using all 23 input features
                for (int j = 0; j < data.numAttributes() - 1; j++) {

                    keyBuilder.append(instance.value(j)).append("|");
                }

                String key = keyBuilder.toString();

                String label = instance.stringValue(
                        data.classIndex());

                combinationCounts.put(
                        key,
                        combinationCounts.getOrDefault(key, 0) + 1);

                labelCounts.putIfAbsent(key, new HashMap<>());

                Map<String, Integer> labels = labelCounts.get(key);

                labels.put(
                        label,
                        labels.getOrDefault(label, 0) + 1);
            }

            int conflictingCombinations = 0;

            for (String key : combinationCounts.keySet()) {

                if (combinationCounts.get(key) > 1) {
                    duplicateRows += combinationCounts.get(key) - 1;
                }

                if (labelCounts.get(key).size() > 1) {
                    conflictingCombinations++;
                }
            }

            System.out.println("===== DUPLICATE FEATURE ANALYSIS =====");

            System.out.println("Total Records: " + data.numInstances());

            System.out.println("Unique Feature Combinations: "
                    + combinationCounts.size());

            System.out.println("Repeated Feature Rows: "
                    + duplicateRows);

            System.out.println("Conflicting Label Combinations: "
                    + conflictingCombinations);

            System.out.println("\nAnalysis Completed!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}