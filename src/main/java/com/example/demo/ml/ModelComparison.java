package com.example.demo.ml;

import java.io.File;
import java.util.Random;

import weka.classifiers.Classifier;
import weka.classifiers.Evaluation;
import weka.classifiers.functions.Logistic;
import weka.classifiers.functions.SMO;
import weka.classifiers.trees.J48;
import weka.classifiers.trees.RandomForest;
import weka.core.Instances;
import weka.core.converters.CSVLoader;
import weka.filters.Filter;
import weka.filters.unsupervised.attribute.Remove;

public class ModelComparison {

    public static void main(String[] args) {

        try {

            // Load Dataset

            CSVLoader loader = new CSVLoader();

            loader.setSource(
                    new File("dataset/lung_cancer_cleaned.csv"));

            Instances data = loader.getDataSet();

            // Remove Index and Patient ID

            Remove remove = new Remove();

            remove.setAttributeIndices("1-2");

            remove.setInputFormat(data);

            data = Filter.useFilter(data, remove);

            // Set Target Attribute

            data.setClassIndex(data.numAttributes() - 1);

            data.randomize(new Random(42));

            System.out.println("====================================");
            System.out.println(" MACHINE LEARNING MODEL COMPARISON ");
            System.out.println("====================================");

            System.out.println("Total Records: " + data.numInstances());

            System.out.println("Total Attributes: " + data.numAttributes());

            System.out.println("Evaluation: 5-Fold Cross Validation");

            System.out.println("------------------------------------");


            // Create Models

            Classifier[] models = {

                new RandomForest(),

                new J48(),

                new Logistic(),

                new SMO()

            };

            String[] modelNames = {

                "Random Forest",

                "Decision Tree",

                "Logistic Regression",

                "Support Vector Machine"

            };


            // Evaluate Models

            for (int i = 0; i < models.length; i++) {

                System.out.println("\nModel: " + modelNames[i]);

                Evaluation evaluation = new Evaluation(data);

                evaluation.crossValidateModel(
                        models[i],
                        data,
                        5,
                        new Random(42)
                );

                System.out.println(
                        "Accuracy: "
                        + String.format("%.2f%%", evaluation.pctCorrect())
                );

                System.out.println(
                        "Precision: "
                        + String.format("%.4f", evaluation.weightedPrecision())
                );

                System.out.println(
                        "Recall: "
                        + String.format("%.4f", evaluation.weightedRecall())
                );

                System.out.println(
                        "F1 Score: "
                        + String.format("%.4f", evaluation.weightedFMeasure())
                );

                System.out.println("------------------------------------");

            }

            System.out.println("\nModel Comparison Completed!");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            e.printStackTrace();

        }

    }

}