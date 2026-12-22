package com.example.demo.controller;

import java.util.Arrays;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.PredictionHistory;
import com.example.demo.repository.PredictionHistoryRepository;
import com.example.demo.service.PredictionService;

@RestController
@RequestMapping("/api")
public class PredictionController {

    private final PredictionService predictionService;

    private final PredictionHistoryRepository historyRepository;

    public PredictionController(
            PredictionService predictionService,
            PredictionHistoryRepository historyRepository) {

        this.predictionService = predictionService;
        this.historyRepository = historyRepository;
    }

    @PostMapping("/predict")
    public Map<String, String> predict(
            @RequestBody double[] patientData) {

        // Generate machine learning prediction
        String result = predictionService.predictRisk(patientData);

        // Create prediction history record
        PredictionHistory history = new PredictionHistory();

        history.setAge((int) patientData[0]);

        if (patientData[1] == 1) {
            history.setGender("Male");
        } else if (patientData[1] == 2) {
            history.setGender("Female");
        } else {
            history.setGender("Unknown");
        }

        history.setPatientData(Arrays.toString(patientData));

        history.setPredictedRiskLevel(result);

        // Save prediction into MySQL
        historyRepository.save(history);

        return Map.of(
                "predictedRiskLevel", result,
                "message", "Prediction saved successfully!"
        );
    }
}