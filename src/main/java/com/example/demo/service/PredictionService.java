package com.example.demo.service;

import java.io.File;

import org.springframework.stereotype.Service;

import weka.classifiers.trees.RandomForest;
import weka.core.DenseInstance;
import weka.core.Instances;
import weka.core.SerializationHelper;
import weka.core.converters.CSVLoader;
import weka.filters.Filter;
import weka.filters.unsupervised.attribute.Remove;

@Service
public class PredictionService {

    private RandomForest model;
    private Instances trainingStructure;

    public PredictionService() {

        try {

            // Load saved model
            model = (RandomForest) SerializationHelper.read(
                    "dataset/random_forest.model");

            // Load dataset structure
            CSVLoader loader = new CSVLoader();

            loader.setSource(new File("dataset/lung_cancer_cleaned.csv"));

            Instances data = loader.getDataSet();

            // Remove ID columns
            Remove remove = new Remove();

            remove.setAttributeIndices("1-2");

            remove.setInputFormat(data);

            trainingStructure = Filter.useFilter(data, remove);

            trainingStructure.setClassIndex(
                    trainingStructure.numAttributes() - 1);

            System.out.println("Prediction Service Ready!");

        } catch (Exception e) {

            throw new IllegalStateException(
                    "Unable to load prediction model.", e);
        }
    }

    public String predictRisk(double[] patientData) {

        try {

            if (patientData == null || patientData.length != 23) {
                throw new IllegalArgumentException(
                        "Exactly 23 patient input values are required.");
            }

            DenseInstance patient = new DenseInstance(
                    trainingStructure.numAttributes());

            patient.setDataset(trainingStructure);

            // Set 23 patient input values
            for (int i = 0; i < patientData.length; i++) {

                patient.setValue(i, patientData[i]);

            }

            // Set target column as missing
            patient.setMissing(trainingStructure.classIndex());

            // Predict risk level
            double prediction = model.classifyInstance(patient);

            return trainingStructure.classAttribute()
                    .value((int) prediction);

        } catch (Exception e) {

            throw new RuntimeException("Prediction failed.", e);
        }
    }
}