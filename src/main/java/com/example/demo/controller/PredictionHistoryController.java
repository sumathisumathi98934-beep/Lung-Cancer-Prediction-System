package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.model.PredictionHistory;
import com.example.demo.repository.PredictionHistoryRepository;

@Controller
public class PredictionHistoryController {

    private final PredictionHistoryRepository historyRepository;

    public PredictionHistoryController(
            PredictionHistoryRepository historyRepository) {

        this.historyRepository = historyRepository;
    }

    @GetMapping("/history")
    public String showHistory(Model model) {

        List<PredictionHistory> history =
                historyRepository.findAll();

        model.addAttribute("history", history);

        return "history";
    }

    // Dashboard Statistics API

    @GetMapping("/api/history/stats")
    @ResponseBody
    public Map<String, Long> getStatistics() {

        List<PredictionHistory> records =
                historyRepository.findAll();

        long total = records.size();

        long low = records.stream()
                .filter(r -> "Low".equals(r.getPredictedRiskLevel()))
                .count();

        long medium = records.stream()
                .filter(r -> "Medium".equals(r.getPredictedRiskLevel()))
                .count();

        long high = records.stream()
                .filter(r -> "High".equals(r.getPredictedRiskLevel()))
                .count();

        Map<String, Long> statistics = new HashMap<>();

        statistics.put("total", total);
        statistics.put("low", low);
        statistics.put("medium", medium);
        statistics.put("high", high);

        return statistics;
    }
}