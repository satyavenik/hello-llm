package com.example.demo.model;

public class LlmRequest {
    private String prompt;

    public LlmRequest() {
    }

    public LlmRequest(String prompt) {
        this.prompt = prompt;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }
}