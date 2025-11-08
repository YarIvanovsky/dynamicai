package com.example.dynamicai.service;

import com.example.dynamicai.model.User;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final AIClientFactory clientFactory;

    public AIService(AIClientFactory clientFactory) {
        this.clientFactory = clientFactory;
    }

    public String generateForUser(User user, String prompt) {
        AIClient client = clientFactory.createClient(user.provider(), user.apiKey());
        return client.generate(prompt);
    }
}
