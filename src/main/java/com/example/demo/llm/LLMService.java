package com.example.demo.llm;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LLMService {

    private final String OLLAMA_URL =
            "http://localhost:11434/api/generate";

    private final String MODEL =
            "qwen2.5:7b-instruct";

    private final RestTemplate restTemplate = new RestTemplate();

    public String generateResponse(String question) {

        String prompt =
                "You are a helpful educational AI assistant for a Lung Cancer Prediction project. "
                + "Answer questions about lung health and lung cancer in simple language. "
                + "Provide educational information only. "
                + "Never diagnose a person or claim that a machine learning prediction "
                + "confirms cancer. Encourage users to consult qualified healthcare professionals "
                + "for medical concerns.\n\n"
                + "User Question: " + question;

        Map<String, Object> request = Map.of(
                "model", MODEL,
                "prompt", prompt,
                "stream", false
        );

        try {

            Map response = restTemplate.postForObject(
                    OLLAMA_URL,
                    request,
                    Map.class
            );

            if (response == null || response.get("response") == null) {
                return "Unable to generate a response.";
            }

            return response.get("response").toString();

        } catch (Exception e) {

            return "Error connecting to Ollama: " + e.getMessage();

        }
    }
}