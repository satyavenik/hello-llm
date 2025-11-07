package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AiChatRequest {
    @NotBlank(message = "Prompt cannot be empty")
    @Size(min = 1, max = 4000, message = "Prompt must be between 1 and 4000 characters")
    private String prompt;

    private String model = "gpt-4"; // default model
}
