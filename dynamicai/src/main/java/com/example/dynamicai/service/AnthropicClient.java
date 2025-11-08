package com.example.dynamicai.service;

public class AnthropicClient implements AIClient {

    private final String apiKey;

    public AnthropicClient(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String generate(String prompt) {
        // simulate calling Anthropic API
        return "[Anthropic] Response to: " + prompt + " (key=" + apiKey.substring(0, 5) + "...)";
    }
}
