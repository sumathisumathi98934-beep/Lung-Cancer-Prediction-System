package com.example.demo.ml;

import java.io.File;
import java.util.Arrays;

import weka.core.Attribute;
import weka.core.Instances;
import weka.core.converters.CSVLoader;

public class DatasetInvestigation {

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

            data.setClassIndex(data.numAttributes() - 1);

            System.out.println("====================================");
            System.out.println(" DATASET INVESTIGATION REPORT ");
            System.out.println("====================================");

            System.out.println("Total Records: " + data.numInstances());

            System.out.println("Total Attributes: " + data.numAttributes());

            System.out.println("Target Attribute: "
                    + data.classAttribute().name());


            // Display class distribution

            System.out.println("\n====== TARGET CLASS DISTRIBUTION ======");

            int[] classCounts = new int[data.numClasses()];

            for (int i = 0; i < data.numInstances(); i++) {

                int classValue = (int) data.instance(i).classValue();

                classCounts[classValue]++;

            }

            for (int i = 0; i < data.numClasses(); i++) {

                System.out.println(
                        data.classAttribute().value(i)
                        + " : " + classCounts[i]);

            }


            // Analyze each attribute

            System.out.println("\n====== ATTRIBUTE ANALYSIS ======");

            for (int i = 0; i < data.numAttributes() - 1; i++) {

                Attribute attribute = data.attribute(i);

                System.out.println("\nAttribute: " + attribute.name());

                if (attribute.isNumeric()) {

                    double min = Double.MAX_VALUE;

                    double max = -Double.MAX_VALUE;

                    double sum = 0;

                    for (int j = 0; j < data.numInstances(); j++) {

                        double value = data.instance(j).value(i);

                        min = Math.min(min, value);

                        max = Math.max(max, value);

                        sum += value;

                    }

                    double average = sum / data.numInstances();

                    System.out.println("Minimum: " + min);

                    System.out.println("Maximum: " + max);

                    System.out.println("Average: "
                            + String.format("%.2f", average));

                } else {

                    System.out.println("Nominal Attribute");

                    System.out.println("Values: "
                            + Arrays.toString(
                                    attribute.enumerateValues()
                                            .asIterator()
                                            .hasNext()
                                            ? new String[] {
                                                "Nominal values available"
                                            }
                                            : new String[] {
                                                "No values"
                                            }));

                }

            }


            // Check missing values

            System.out.println("\n====== MISSING VALUE ANALYSIS ======");

            for (int i = 0; i < data.numAttributes(); i++) {

                int missing = 0;

                for (int j = 0; j < data.numInstances(); j++) {

                    if (data.instance(j).isMissing(i)) {

                        missing++;

                    }

                }

                System.out.println(
                        data.attribute(i).name()
                        + " : " + missing);

            }

            System.out.println("\nInvestigation Completed!");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

            e.printStackTrace();

        }

    }

}