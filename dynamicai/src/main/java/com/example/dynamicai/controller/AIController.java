package com.example.dynamicai.controller;

import com.example.dynamicai.config.AppProperties;
import com.example.dynamicai.model.User;
import com.example.dynamicai.model.UserRequest;
import com.example.dynamicai.service.AIService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AIController {
    private final AIService aiService;
    private final AppProperties appProperties;
    private final Map<String, User> users = new ConcurrentHashMap<>();
    
    @PostConstruct
    public void init() {
        // Auto-register test user
        var testUser = appProperties.getTestUser();
        users.put(testUser.getId(), new User(
            testUser.getId(),
            testUser.getProvider(),
            testUser.getApiKey()
        ));
        
        System.out.println("\n=== TEST USER REGISTERED ===");
        System.out.println("User ID: " + testUser.getId());
        System.out.println("Provider: " + testUser.getProvider());
        System.out.println("Use this ID for testing: " + testUser.getId() + "\n");
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @RequestParam String userId,
            @RequestParam String provider,
            @RequestParam String apiKey) {
        
        if (users.containsKey(userId)) {
            return ResponseEntity.badRequest().body("User already exists");
        }
        
        users.put(userId, new User(userId, provider, apiKey));
        return ResponseEntity.ok("User registered successfully");
    }

    @PostMapping("/update-key")
    public ResponseEntity<String> updateApiKey(
            @RequestParam String userId,
            @RequestParam String newApiKey) {
        
        User user = users.get(userId);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        
        users.put(userId, new User(userId, user.provider(), newApiKey));
        return ResponseEntity.ok("API key updated successfully");
    }

    @PostMapping("/generate")
    public ResponseEntity<String> generate(@RequestBody UserRequest request) {
        User user = users.get(request.getUserId());
        if (user == null) {
            return ResponseEntity.badRequest().body("User not found. Please register first.");
        }

        try {
            String response = aiService.generateForUser(user, request.getPrompt());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error generating response: " + e.getMessage());
        }
    }
}
