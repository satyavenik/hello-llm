package com.example.demo.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Component;

/**
 * Default no-op LLM client used when a real LLM client (e.g. Spring AI) isn't available.
 * This bean only registers if no other LlmClient bean is present.
 */
@Component
@ConditionalOnMissingBean(LlmClient.class)
public class NoopLlmClient implements LlmClient {

    @Override
    public String prompt(String prompt) {
        return "[No LLM client configured] Received prompt: " + prompt;
    }
}

