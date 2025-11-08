package com.example.dynamicai.config;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@EnableAutoConfiguration
@Profile("!test")
public class AiConfig {
    // In demo app, this can remain empty.
    // We're not connecting to real AI providers,
    // so there's no need to exclude their auto-configuration.
}