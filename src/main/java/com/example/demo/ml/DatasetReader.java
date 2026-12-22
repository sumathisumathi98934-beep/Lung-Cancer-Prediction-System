package com.example.demo.ml;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DatasetReader {

    public static void main(String[] args) {

        String filePath = "dataset/lung_cancer.csv";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {

                System.out.println(line);
                count++;

                if (count == 10) {
                    break;
                }
            }

            System.out.println("\nDataset reading successful!");

        } catch (IOException e) {
            System.out.println("Error reading dataset: " + e.getMessage());
        }
    }
}