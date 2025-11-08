package com.example.dynamicai.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AIService {

    // No direct OpenAiChatModel injection
    // private final OpenAiChatModel openAiChatModel; // ❌ remove

    // In-memory demo storage
    private final Map<String, String> userApiKeys = new ConcurrentHashMap<>();
    private final Map<String, String> userProviders = new ConcurrentHashMap<>();

    public void registerUser(String userId, String provider, String apiKey) {
        if (!provider.equalsIgnoreCase("openai") && !provider.equalsIgnoreCase("anthropic")) {
            throw new IllegalArgumentException("Unsupported provider");
        }
        userApiKeys.put(userId, apiKey);
        userProviders.put(userId, provider.toLowerCase());
    }

    public void updateApiKey(String userId, String newApiKey) {
        if (!userApiKeys.containsKey(userId)) {
            throw new IllegalArgumentException("User not found");
        }
        userApiKeys.put(userId, newApiKey);
    }

    public String generateForUser(String userId, String prompt) {
        if (!userApiKeys.containsKey(userId)) {
            throw new IllegalArgumentException("User not registered");
        }
        String provider = userProviders.get(userId);
        return "Mock AI response from " + provider + " for prompt: " + prompt;
    }
}
