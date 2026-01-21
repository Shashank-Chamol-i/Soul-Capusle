package com.backend.SoulApp.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AiController {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.model}")
    private String model;

    private static final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/%s:generateContent?key=%s";

    @PostMapping("/chat")
    public ResponseEntity<Map<String, Object>> chat(@RequestBody Map<String, String> request) {
        String userPrompt = request.get("prompt");

        if (userPrompt == null || userPrompt.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "content", "Prompt cannot be empty."
            ));
        }


        String combinedPrompt = userPrompt.trim() +
                "\n\nAnalyze the emotions of the user only under 20 words with little bit of your own emotion spices.";

        try {
            Map<String, Object> contentPart = Map.of("text", combinedPrompt);
            Map<String, Object> content = Map.of("parts", new Object[]{contentPart});
            Map<String, Object> requestBody = Map.of("contents", new Object[]{content});

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            RestTemplate restTemplate = new RestTemplate();

            String url = String.format(GEMINI_URL, model, apiKey);

            ResponseEntity<Map> responseEntity =
                    restTemplate.postForEntity(url, entity, Map.class);

            Map<String, Object> responseBody = responseEntity.getBody();
            String responseText = extractTextFromGeminiResponse(responseBody);

            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "content", responseText
            ));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "error",
                    "content", "Gemini processing failed: " + e.getMessage()
            ));
        }
    }

    private String extractTextFromGeminiResponse(Map<String, Object> responseBody) {
        try {
            if (responseBody == null) return "No response received.";
            var candidates = (List<?>) responseBody.get("candidates");
            if (candidates == null || candidates.isEmpty()) return "No candidates found.";
            var candidate = (Map<?, ?>) candidates.get(0);
            var content = (Map<?, ?>) candidate.get("content");
            var parts = (List<?>) content.get("parts");
            if (parts == null || parts.isEmpty()) return "No parts found.";
            var part = (Map<?, ?>) parts.get(0);
            return (String) part.get("text");
        } catch (Exception e) {
            return "Error parsing Gemini response: " + e.getMessage();
        }
    }
}
