package com.example.llmlearningassistantapp.network;

// These imports are needed for Retrofit
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

// This class creates and returns the Retrofit service
public class RetrofitClient {

    // This is the local backend URL for emulator
    private static final String BASE_URL = "http://10.0.2.2:3000/";

    // This stores one Retrofit instance
    private static Retrofit retrofit;

    // This method returns the API service
    public static ApiService getApiService() {

        // This creates Retrofit only once
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }

        // This returns the API service
        return retrofit.create(ApiService.class);
    }
}