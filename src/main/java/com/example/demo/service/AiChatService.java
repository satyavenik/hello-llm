package com.example.demo.service;

import com.example.demo.exception.AiServiceException;
import com.example.demo.model.AiChatRequest;
import com.example.demo.model.AiChatResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@Service
public class AiChatService {
    private static final Logger log = LoggerFactory.getLogger(AiChatService.class);
    private static final Duration TIMEOUT = Duration.ofSeconds(30);

    private final WebClient webClient;
    private final String defaultModel;

    public AiChatService(
            @Value("${spring.ai.openai.api-key}") String apiKey,
            @Value("${spring.ai.openai.model:gpt-5-nano}") String defaultModel,
            @Value("${spring.ai.openai.base-url:https://api.openai.com}") String baseUrl) {
        this.defaultModel = defaultModel;
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .build();
    }

    /**
     * Process an AI chat request and generate a response
     * @param request The chat request containing the prompt and optional model
     * @return AiChatResponse containing the generated content
     * @throws AiServiceException if the API call fails or returns invalid response
     */
    public AiChatResponse processRequest(AiChatRequest request) {
        log.debug("Processing AI chat request with model: {}", request.getModel());

        String modelToUse = request.getModel() != null ? request.getModel() : defaultModel;

        Map<String, Object> body = Map.of(
                "model", modelToUse,
                "messages", List.of(
                    Map.of("role", "system", "content", "You are a helpful assistant."),
                    Map.of("role", "user", "content", request.getPrompt())
                ),
                "max_completion_tokens", 2048
        );

        log.debug("Request body: {}", body);

        try {
            return webClient.post()
                    .uri("/v1/chat/completions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .timeout(TIMEOUT)
                    .map(this::processApiResponse)
                    .onErrorMap(WebClientResponseException.class, e -> {
                        log.error("API Error Response: {}", e.getResponseBodyAsString());
                        return new AiServiceException(
                            String.format("API call failed: %s - Response: %s",
                                e.getMessage(),
                                e.getResponseBodyAsString()),
                            "API_ERROR",
                            e);
                    })
                    .onErrorMap(Exception.class,
                        e -> new AiServiceException("Unexpected error: " + e.getMessage(), "INTERNAL_ERROR", e))
                    .block();
        } catch (Exception e) {
            log.error("Error processing AI request", e);
            throw new AiServiceException("Failed to process AI request", "PROCESSING_ERROR", e);
        }
    }

    private AiChatResponse processApiResponse(Map<?, ?> response) {
        log.debug("Processing API response");

        List<?> choices = (List<?>) response.get("choices");
        if (choices == null || choices.isEmpty()) {
            throw new AiServiceException("No response choices available", "NO_CHOICES");
        }

        Map<?, ?> first = (Map<?, ?>) choices.get(0);
        Map<?, ?> message = (Map<?, ?>) first.get("message");

        if (message == null) {
            throw new AiServiceException("Invalid response format", "INVALID_RESPONSE");
        }

        String content = (String) message.get("content");
        String model = (String) response.get("model");

        return AiChatResponse.builder()
                .content(content)
                .model(model)
                .build();
    }
}
