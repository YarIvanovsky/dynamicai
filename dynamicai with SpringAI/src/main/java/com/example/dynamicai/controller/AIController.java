package com.example.dynamicai.controller;

import com.example.dynamicai.model.UserRequest;
import com.example.dynamicai.service.AIService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AIController {
    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @RequestParam String userId,
            @RequestParam String provider,
            @RequestParam String apiKey) {
        
        try {
            aiService.registerUser(userId, provider, apiKey);
            return ResponseEntity.ok("User registered successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/update-key")
    public ResponseEntity<String> updateApiKey(
            @RequestParam String userId,
            @RequestParam String newApiKey) {

        try {
            aiService.updateApiKey(userId, newApiKey);
            return ResponseEntity.ok("API key updated successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PostMapping("/generate")
    public ResponseEntity<String> generateText(@RequestBody UserRequest request) {
        try {
            String response = aiService.generateForUser(request.getUserId(), request.getPrompt());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error generating text: " + e.getMessage());
        }
    }
}
