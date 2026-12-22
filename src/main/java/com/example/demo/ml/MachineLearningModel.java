package com.example.demo.ml;

import java.io.File;
import java.util.Random;

import weka.classifiers.Evaluation;
import weka.classifiers.trees.RandomForest;
import weka.core.Instances;
import weka.core.SerializationHelper;
import weka.core.converters.CSVLoader;
import weka.filters.Filter;
import weka.filters.unsupervised.attribute.Remove;

public class MachineLearningModel {

    public static void main(String[] args) {

        try {

            // Step 1: Load cleaned dataset
            CSVLoader loader = new CSVLoader();

            loader.setSource(new File("dataset/lung_cancer_cleaned.csv"));

            Instances data = loader.getDataSet();

            // Step 2: Set target column
            data.setClassIndex(data.numAttributes() - 1);

            System.out.println("Dataset Loaded Successfully!");
            System.out.println("Total Records: " + data.numInstances());
            System.out.println("Total Attributes: " + data.numAttributes());

            // Step 3: Remove unnecessary ID columns
            Remove remove = new Remove();

            remove.setAttributeIndices("1-2");

            remove.setInputFormat(data);

            Instances cleanedData = Filter.useFilter(data, remove);

            cleanedData.setClassIndex(cleanedData.numAttributes() - 1);

            // Step 4: Randomize dataset
            cleanedData.randomize(new Random(42));

            // Step 5: Split dataset into 80% training and 20% testing
            cleanedData.stratify(5);

            Instances trainingData = cleanedData.trainCV(5, 0);

            Instances testingData = cleanedData.testCV(5, 0);

            System.out.println("\nTraining Records: " + trainingData.numInstances());
            System.out.println("Testing Records: " + testingData.numInstances());

            // Step 6: Create Random Forest model
            RandomForest model = new RandomForest();

            model.setNumIterations(100);

            // Step 7: Train the model
            model.buildClassifier(trainingData);

            System.out.println("\nRandom Forest Model Trained Successfully!");

            // Step 8: Save trained model
            SerializationHelper.write(
                    "dataset/random_forest.model", model);

            System.out.println("Model Saved Successfully!");

            // Step 9: Evaluate the model
            Evaluation evaluation = new Evaluation(trainingData);

            evaluation.evaluateModel(model, testingData);

            // Step 10: Display performance
            System.out.println("\n====== MODEL PERFORMANCE ======");

            System.out.println("Accuracy: "
                    + String.format("%.2f%%", evaluation.pctCorrect()));

            System.out.println("\nPrecision, Recall and F1 Score:");

            System.out.println(evaluation.toClassDetailsString());

            System.out.println("\nConfusion Matrix:");

            System.out.println(evaluation.toMatrixString());

            System.out.println("\nMachine Learning Process Completed!");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            e.printStackTrace();
        }
    }
}