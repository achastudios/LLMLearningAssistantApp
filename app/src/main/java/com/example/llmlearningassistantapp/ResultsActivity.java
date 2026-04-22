package com.example.llmlearningassistantapp;

// These imports are needed for activity actions
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

// These imports are needed for model and network classes
import com.example.llmlearningassistantapp.model.LlmRequest;
import com.example.llmlearningassistantapp.model.LlmResponse;
import com.example.llmlearningassistantapp.network.RetrofitClient;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

// This activity shows prompt, response, loading, failure, and result cards
public class ResultsActivity extends AppCompatActivity {

    // These variables connect to the XML views
    private TextView tvResultsTitle, tvPrompt, tvResponse, tvError;
    private TextView tvCard1Title, tvCard1Body, tvCard2Title, tvCard2Body, tvCard3Title, tvCard3Body;
    private ProgressBar progressBar;
    private Button btnRetry, btnContinue;
    private View resultCardsContainer;

    // These variables store passed data
    private String username;
    private String topic;
    private String lessonIntro;
    private String question;
    private String selectedAnswer;
    private String correctAnswer;
    private String utility;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the screen opens
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_results.xml
        setContentView(R.layout.activity_results);

        // These lines connect Java variables to XML ids
        tvResultsTitle = findViewById(R.id.tvResultsTitle);
        tvPrompt = findViewById(R.id.tvPrompt);
        tvResponse = findViewById(R.id.tvResponse);
        tvError = findViewById(R.id.tvError);
        tvCard1Title = findViewById(R.id.tvCard1Title);
        tvCard1Body = findViewById(R.id.tvCard1Body);
        tvCard2Title = findViewById(R.id.tvCard2Title);
        tvCard2Body = findViewById(R.id.tvCard2Body);
        tvCard3Title = findViewById(R.id.tvCard3Title);
        tvCard3Body = findViewById(R.id.tvCard3Body);
        progressBar = findViewById(R.id.progressBar);
        btnRetry = findViewById(R.id.btnRetry);
        btnContinue = findViewById(R.id.btnContinue);
        resultCardsContainer = findViewById(R.id.resultCardsContainer);

        // These lines get the passed values
        username = getIntent().getStringExtra("username");
        topic = getIntent().getStringExtra("topic");
        lessonIntro = getIntent().getStringExtra("lessonIntro");
        question = getIntent().getStringExtra("question");
        selectedAnswer = getIntent().getStringExtra("selectedAnswer");
        correctAnswer = getIntent().getStringExtra("correctAnswer");
        utility = getIntent().getStringExtra("utility");

        // This shows the title based on utility
        if ("hint".equals(utility)) {
            tvResultsTitle.setText("Generated Hint");
            resultCardsContainer.setVisibility(View.GONE);
        } else if ("explain".equals(utility)) {
            tvResultsTitle.setText("Answer Explanation");
            resultCardsContainer.setVisibility(View.GONE);
        } else if ("summary".equals(utility)) {
            tvResultsTitle.setText("Lesson Summary");
            resultCardsContainer.setVisibility(View.GONE);
        } else {
            tvResultsTitle.setText("Your Results");
            resultCardsContainer.setVisibility(View.VISIBLE);

            // These lines fill the result cards
            tvCard1Title.setText("1. Question 1");
            tvCard1Body.setText("Response from the model that you're using");

            tvCard2Title.setText("2. Question 2");
            tvCard2Body.setText("Response from the model that you're using");

            tvCard3Title.setText("3. Question 3");
            tvCard3Body.setText("Response from the model that you're using");
        }

        // This retries the request
        btnRetry.setOnClickListener(v -> loadResult());

        // This continues back to dashboard
        btnContinue.setOnClickListener(v -> {
            Intent intent = new Intent(ResultsActivity.this, DashboardActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
        });

        // This loads the result
        loadResult();
    }

    // This method sends the request to the backend
    private void loadResult() {

        // This skips backend prompt display for final result summary page
        if ("results".equals(utility)) {
            progressBar.setVisibility(View.GONE);
            tvError.setVisibility(View.GONE);
            btnRetry.setVisibility(View.GONE);
            tvPrompt.setText("Task completed successfully.");
            tvResponse.setText("The system generated result feedback and displayed it in the result cards below.");
            return;
        }

        // This creates the request object
        LlmRequest request = new LlmRequest(
                username,
                topic,
                lessonIntro,
                question,
                selectedAnswer,
                correctAnswer,
                utility
        );

        // This shows loading state
        showLoading();

        // This sends the request to the backend
        RetrofitClient.getApiService().getLlmFeedback(request).enqueue(new Callback<LlmResponse>() {

            @Override
            public void onResponse(Call<LlmResponse> call, Response<LlmResponse> response) {

                // This checks if the response succeeded
                if (response.isSuccessful() && response.body() != null) {
                    showSuccess(response.body().getPrompt(), response.body().getResponse());
                } else {
                    showError("Backend returned an unsuccessful response.");
                }
            }

            @Override
            public void onFailure(Call<LlmResponse> call, Throwable t) {
                showError("Failed to connect to backend.\n\n" + t.getMessage());
            }
        });
    }

    // This method shows the loading state
    private void showLoading() {
        progressBar.setVisibility(View.VISIBLE);
        tvError.setVisibility(View.GONE);
        btnRetry.setVisibility(View.GONE);
        tvPrompt.setText("Generating prompt...");
        tvResponse.setText("Waiting for model response...");
    }

    // This method shows success state
    private void showSuccess(String prompt, String response) {
        progressBar.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);
        btnRetry.setVisibility(View.GONE);
        tvPrompt.setText(prompt);
        tvResponse.setText(response);
    }

    // This method shows failure state
    private void showError(String message) {
        progressBar.setVisibility(View.GONE);
        tvError.setVisibility(View.VISIBLE);
        btnRetry.setVisibility(View.VISIBLE);
        tvError.setText(message);
    }
}