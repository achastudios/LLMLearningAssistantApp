package com.example.llmlearningassistantapp.model;

// This class stores the backend response
public class LlmResponse {

    // These variables store prompt and response
    private String prompt;
    private String response;

    // These getter methods return the response values
    public String getPrompt() {
        return prompt;
    }

    public String getResponse() {
        return response;
    }
}