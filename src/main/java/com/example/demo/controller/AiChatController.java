package com.example.demo.controller;

import com.example.demo.model.AiChatRequest;
import com.example.demo.model.AiChatResponse;
import com.example.demo.service.AiChatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/chat")
@Tag(name = "AI Chat API", description = "API endpoints for interacting with AI chat models")
@Validated
public class AiChatController {
    private static final Logger log = LoggerFactory.getLogger(AiChatController.class);
    private final AiChatService aiChatService;

    public AiChatController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @Operation(summary = "Generate AI chat response",
            description = "Sends a prompt to the AI model and receives a generated response")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully generated response",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = AiChatResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request parameters"),
            @ApiResponse(responseCode = "503", description = "AI service unavailable")
    })
    @PostMapping(value = "/generate",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AiChatResponse> generateResponse(
            @Valid @RequestBody AiChatRequest request) {
        log.info("Received chat generation request");
        AiChatResponse response = aiChatService.processRequest(request);
        log.debug("Generated response with model: {}", response.getModel());
        return ResponseEntity.ok(response);
    }
}
