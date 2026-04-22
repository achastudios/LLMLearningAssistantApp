package com.example.llmlearningassistantapp.network;

// These imports are needed for request and response classes
import com.example.llmlearningassistantapp.model.LlmRequest;
import com.example.llmlearningassistantapp.model.LlmResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

// This interface defines the backend endpoint
public interface ApiService {

    // This sends the LLM request to the backend
    @POST("llm-feedback")
    Call<LlmResponse> getLlmFeedback(@Body LlmRequest request);
}