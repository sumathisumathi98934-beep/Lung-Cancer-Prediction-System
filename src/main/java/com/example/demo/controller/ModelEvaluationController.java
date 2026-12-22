package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ModelEvaluationController {

    @GetMapping("/model-evaluation")
    public String modelEvaluation() {
        return "model-evaluation";
    }
}