package com.example.demo.ml;

import java.io.File;

import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.CSVLoader;

public class FeatureRangeAnalysis {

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

            System.out.println("===== FEATURE RANGE ANALYSIS =====");

            for (int i = 0; i < data.numAttributes() - 1; i++) {

                System.out.println(
                        "\nFeature: " + data.attribute(i).name());

                for (int c = 0; c < data.numClasses(); c++) {

                    double min = Double.MAX_VALUE;
                    double max = -Double.MAX_VALUE;

                    for (int j = 0; j < data.numInstances(); j++) {

                        Instance instance = data.instance(j);

                        if ((int) instance.classValue() == c) {

                            double value = instance.value(i);

                            min = Math.min(min, value);
                            max = Math.max(max, value);
                        }
                    }

                    System.out.println(
                            data.classAttribute().value(c)
                            + " Range: "
                            + min + " - " + max);
                }
            }

            System.out.println("\nRange Analysis Completed!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}