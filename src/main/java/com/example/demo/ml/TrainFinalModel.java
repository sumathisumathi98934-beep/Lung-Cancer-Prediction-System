package com.example.demo.ml;

import java.io.File;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import weka.classifiers.trees.RandomForest;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.SerializationHelper;
import weka.core.converters.CSVLoader;

public class TrainFinalModel {

    public static void main(String[] args) {

        try {

            // Load cleaned dataset
            CSVLoader loader = new CSVLoader();
            loader.setSource(
                    new File("dataset/lung_cancer_cleaned.csv"));

            Instances data = loader.getDataSet();

            // Remove Index and Patient ID
            data.deleteAttributeAt(1);
            data.deleteAttributeAt(0);

            // Set target column
            data.setClassIndex(data.numAttributes() - 1);

            // Remove duplicate feature combinations
            Instances uniqueData = new Instances(data, 0);

            Set<String> seen = new HashSet<>();

            for (int i = 0; i < data.numInstances(); i++) {

                Instance instance = data.instance(i);

                StringBuilder key = new StringBuilder();

                for (int j = 0; j < data.numAttributes() - 1; j++) {
                    key.append(instance.value(j)).append("|");
                }

                if (seen.add(key.toString())) {
                    uniqueData.add((Instance) instance.copy());
                }
            }

            System.out.println("===== FINAL MODEL TRAINING =====");

            System.out.println("Original Records: "
                    + data.numInstances());

            System.out.println("Unique Records: "
                    + uniqueData.numInstances());

            // Create Random Forest
            RandomForest model = new RandomForest();

            model.setNumIterations(100);
            model.setSeed(42);

            // Train model using unique records
            model.buildClassifier(uniqueData);

            // Save trained model
            File modelFile = new File(
                    "dataset/random_forest.model");

            SerializationHelper.write(
                    modelFile.getPath(), model);

            System.out.println("\nRandom Forest Training Completed!");

            System.out.println("Training Records: "
                    + uniqueData.numInstances());

            System.out.println("Number of Trees: 100");

            System.out.println("Model Saved Successfully!");

            System.out.println("Model Location: "
                    + modelFile.getAbsolutePath());

        } catch (Exception e) {

            System.out.println("Model Training Failed!");
            e.printStackTrace();
        }
    }
}