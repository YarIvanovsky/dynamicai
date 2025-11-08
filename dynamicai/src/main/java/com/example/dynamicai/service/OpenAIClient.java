package com.example.dynamicai.service;

public class OpenAIClient implements AIClient {

    private final String apiKey;

    public OpenAIClient(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String generate(String prompt) {

        return "[OpenAI] Response to: " + prompt + " (key=" + apiKey.substring(0, 5) + "...)";
    }
}
