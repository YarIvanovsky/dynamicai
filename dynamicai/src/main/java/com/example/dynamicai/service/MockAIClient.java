package com.example.dynamicai.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class MockAIClient implements AIClient {
    private final String provider;
    private final Random random = new Random();
    private static final String[] RESPONSES = {
        "I'm doing well, thank you for asking! How can I assist you today?",
        "Hello! I'm an AI assistant. What would you like to know?",
        "Thanks for reaching out! I'm here to help with any questions you have.",
        "Greetings! I'm ready to assist you with your queries.",
        "Hi there! I'm your AI assistant. What can I help you with today?"
    };

    public MockAIClient(String provider) {
        this.provider = provider.toUpperCase();
    }

    @Override
    public String generate(String prompt) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        String response = RESPONSES[random.nextInt(RESPONSES.length)];
        
        return String.format("""
            {
                "id": "mock-resp-%s",
                "object": "chat.completion",
                "created": "%s",
                "model": "%s",
                "choices": [
                    {
                        "message": {
                            "role": "assistant",
                            "content": "%s"
                        },
                        "finish_reason": "stop",
                        "index": 0
                    }
                ],
                "usage": {
                    "prompt_tokens": %d,
                    "completion_tokens": %d,
                    "total_tokens": %d
                },
                "system_fingerprint": "mock-fingerprint-42"
            }
            """,
            random.nextInt(10000),
            timestamp,
            provider.equalsIgnoreCase("openai") ? "gpt-3.5-turbo" : "claude-2",
            response,
            prompt.length() / 4,  // Rough estimate of tokens
            response.length() / 4,
            (prompt.length() + response.length()) / 4
        );
    }
}
