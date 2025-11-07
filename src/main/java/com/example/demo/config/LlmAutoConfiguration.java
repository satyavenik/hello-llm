package com.example.demo.config;

import com.example.demo.service.LlmClient;
import com.example.demo.service.NoopLlmClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LlmAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(LlmClient.class)
    public LlmClient noopLlmClient() {
        return new NoopLlmClient();
    }
}

