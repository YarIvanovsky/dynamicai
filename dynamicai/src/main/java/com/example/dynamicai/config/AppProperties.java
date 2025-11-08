package com.example.dynamicai.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {
    private boolean mockEnabled = true;
    private TestUser testUser = new TestUser();

    @Data
    public static class TestUser {
        private String id = "testuser";
        private String provider = "openai";
        private String apiKey = "testkey123";
    }
}
