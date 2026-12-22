package com.example.demo.ml;

import java.io.File;

import weka.core.Attribute;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.CSVLoader;

public class FeatureTargetAnalysis {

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

            System.out.println("===== FEATURE AND TARGET ANALYSIS =====");

            for (int i = 0; i < data.numAttributes() - 1; i++) {

                Attribute attribute = data.attribute(i);

                System.out.println("\nFeature: " + attribute.name());

                for (int c = 0; c < data.numClasses(); c++) {

                    double sum = 0;
                    int count = 0;

                    for (int j = 0; j < data.numInstances(); j++) {

                        Instance instance = data.instance(j);

                        if ((int) instance.classValue() == c) {

                            sum += instance.value(i);
                            count++;
                        }
                    }

                    if (count > 0) {

                        double average = sum / count;

                        System.out.println(
                                data.classAttribute().value(c)
                                + " Average: "
                                + String.format("%.2f", average));
                    }
                }
            }

            System.out.println("\nAnalysis Completed!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}