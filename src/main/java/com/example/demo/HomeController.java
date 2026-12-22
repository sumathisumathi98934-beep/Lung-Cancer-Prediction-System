package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Lung Cancer Prediction System!";
    }
    
    @GetMapping("/api/home")
    public String test() {
        return "Backend is working successfully!";
    }
}