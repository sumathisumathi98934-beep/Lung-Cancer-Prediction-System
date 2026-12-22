package com.example.demo.ml;

import java.io.File;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import weka.classifiers.Classifier;
import weka.classifiers.Evaluation;
import weka.classifiers.functions.Logistic;
import weka.classifiers.functions.SMO;
import weka.classifiers.trees.J48;
import weka.classifiers.trees.RandomForest;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.CSVLoader;

public class UniqueDatasetEvaluation {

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

                // Use only input features, not target

                for (int j = 0; j < data.numAttributes() - 1; j++) {

                    key.append(instance.value(j)).append("|");

                }

                if (seen.add(key.toString())) {

                    uniqueData.add((Instance) instance.copy());

                }

            }

            System.out.println("====================================");
            System.out.println(" UNIQUE DATASET EVALUATION ");
            System.out.println("====================================");

            System.out.println("Original Records: "
                    + data.numInstances());

            System.out.println("Unique Records: "
                    + uniqueData.numInstances());

            System.out.println("Removed Duplicate Records: "
                    + (data.numInstances() - uniqueData.numInstances()));

            // Randomize unique records

            uniqueData.randomize(new Random(42));

            // Stratified 5-fold cross-validation

            uniqueData.stratify(5);

            System.out.println("\nEvaluation: 5-Fold Cross Validation");
            System.out.println("Dataset: Unique Feature Combinations");

            // Random Forest

            evaluateModel(
                    "Random Forest",
                    new RandomForest(),
                    uniqueData);

            // Decision Tree

            evaluateModel(
                    "Decision Tree",
                    new J48(),
                    uniqueData);

            // Logistic Regression

            evaluateModel(
                    "Logistic Regression",
                    new Logistic(),
                    uniqueData);

            // Support Vector Machine

            evaluateModel(
                    "Support Vector Machine",
                    new SMO(),
                    uniqueData);

            System.out.println("\n====================================");
            System.out.println("Evaluation Completed Successfully!");
            System.out.println("====================================");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            e.printStackTrace();

        }

    }


    private static void evaluateModel(
            String modelName,
            Classifier classifier,
            Instances data) throws Exception {

        Evaluation evaluation = new Evaluation(data);

        // Perform 5-fold cross-validation

        evaluation.crossValidateModel(
                classifier,
                data,
                5,
                new Random(42));

        System.out.println("\n====================================");
        System.out.println("Model: " + modelName);
        System.out.println("====================================");

        // Accuracy

        System.out.printf(
                "Accuracy: %.2f%%%n",
                evaluation.pctCorrect());

        // Precision

        System.out.printf(
                "Precision: %.4f%n",
                evaluation.weightedPrecision());

        // Recall

        System.out.printf(
                "Recall: %.4f%n",
                evaluation.weightedRecall());

        // F1 Score

        System.out.printf(
                "F1 Score: %.4f%n",
                evaluation.weightedFMeasure());

        // Confusion Matrix

        printConfusionMatrix(evaluation, data);

    }


    private static void printConfusionMatrix(
            Evaluation evaluation,
            Instances data) {

        System.out.println("\nConfusion Matrix:");

        double[][] matrix = evaluation.confusionMatrix();

        int numberOfClasses = data.classAttribute().numValues();

        System.out.print("\t");

        // Print predicted class headings

        for (int i = 0; i < numberOfClasses; i++) {

            System.out.print(
                    data.classAttribute().value(i) + "\t");

        }

        System.out.println();

        // Print actual class rows

        for (int i = 0; i < numberOfClasses; i++) {

            System.out.print(
                    data.classAttribute().value(i) + "\t");

            for (int j = 0; j < numberOfClasses; j++) {

                System.out.print(
                        (int) matrix[i][j] + "\t");

            }

            System.out.println();

        }

        System.out.println("\nRows = Actual Classes");
        System.out.println("Columns = Predicted Classes");

    }

}