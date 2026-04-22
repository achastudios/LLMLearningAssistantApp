package com.example.llmlearningassistantapp;

// These imports are needed for activity actions
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// This activity is the home dashboard screen
public class DashboardActivity extends AppCompatActivity {

    // These variables connect to the XML views
    private TextView tvHelloName, tvTaskDue, tvGeneratedTask;
    private Button btnOpenTask, btnGenerateSummary;

    // These variables store the passed user data
    private String username;
    private ArrayList<String> interests;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the screen opens
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_dashboard.xml
        setContentView(R.layout.activity_dashboard);

        // These lines connect Java variables to XML ids
        tvHelloName = findViewById(R.id.tvHelloName);
        tvTaskDue = findViewById(R.id.tvTaskDue);
        tvGeneratedTask = findViewById(R.id.tvGeneratedTask);
        btnOpenTask = findViewById(R.id.btnOpenTask);
        btnGenerateSummary = findViewById(R.id.btnGenerateSummary);

        // These lines get the passed values
        username = getIntent().getStringExtra("username");
        interests = getIntent().getStringArrayListExtra("interests");

        // This sets a fallback name if null
        if (username == null || username.isEmpty()) {
            username = "Student";
        }

        // This shows the dashboard texts
        tvHelloName.setText("Hello,\n" + username);
        tvTaskDue.setText("You have 1 task due");
        tvGeneratedTask.setText("Generated Task 1\nSmall Description for the generated Task");

        // This opens the task screen
        btnOpenTask.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, TaskActivity.class);
            intent.putExtra("username", username);
            intent.putStringArrayListExtra("interests", interests);
            startActivity(intent);
        });

        // This opens the results screen directly for lesson summary utility
        btnGenerateSummary.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ResultsActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("topic", "Data Structures");
            intent.putExtra("lessonIntro", "A stack follows the Last In, First Out principle. The last item added is the first item removed.");
            intent.putExtra("question", "Produce a short summary of this lesson.");
            intent.putExtra("selectedAnswer", "");
            intent.putExtra("correctAnswer", "");
            intent.putExtra("utility", "summary");
            startActivity(intent);
        });
    }
}