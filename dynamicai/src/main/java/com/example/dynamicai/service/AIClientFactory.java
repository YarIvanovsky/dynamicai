package com.example.dynamicai.service;

import com.example.dynamicai.config.AppProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AIClientFactory {
    private final AppProperties appProperties;

    public AIClient createClient(String provider, String apiKey) {
        if (provider == null || apiKey == null) {
            throw new IllegalArgumentException("Provider or API key cannot be null");
        }
        
        return appProperties.isMockEnabled() 
            ? new MockAIClient(provider)
            : switch (provider.toLowerCase()) {
                case "openai" -> new OpenAIClient(apiKey);
                case "anthropic" -> new AnthropicClient(apiKey);
                default -> throw new IllegalArgumentException("Unsupported provider: " + provider);
            };
    }
}
