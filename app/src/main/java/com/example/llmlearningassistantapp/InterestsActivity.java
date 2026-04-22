package com.example.llmlearningassistantapp;

// These imports are needed for activity actions
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// This activity collects the student's interests
public class InterestsActivity extends AppCompatActivity {

    // These variables connect to the XML views
    private CheckBox cbAlgorithms, cbDataStructures, cbWebDevelopment, cbTesting;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the screen opens
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_interests.xml
        setContentView(R.layout.activity_interests);

        // These lines connect Java variables to XML ids
        cbAlgorithms = findViewById(R.id.cbAlgorithms);
        cbDataStructures = findViewById(R.id.cbDataStructures);
        cbWebDevelopment = findViewById(R.id.cbWebDevelopment);
        cbTesting = findViewById(R.id.cbTesting);
        btnNext = findViewById(R.id.btnNext);

        // This runs when the next button is clicked
        btnNext.setOnClickListener(v -> {

            // This stores the selected interests
            ArrayList<String> selectedInterests = new ArrayList<>();

            if (cbAlgorithms.isChecked()) selectedInterests.add("Algorithms");
            if (cbDataStructures.isChecked()) selectedInterests.add("Data Structures");
            if (cbWebDevelopment.isChecked()) selectedInterests.add("Web Development");
            if (cbTesting.isChecked()) selectedInterests.add("Testing");

            // This checks if at least one topic was selected
            if (selectedInterests.isEmpty()) {
                Toast.makeText(this, "Please select at least one interest", Toast.LENGTH_SHORT).show();
                return;
            }

            // This gets the username from the previous screen
            String username = getIntent().getStringExtra("username");

            // This opens the dashboard screen
            Intent intent = new Intent(InterestsActivity.this, DashboardActivity.class);
            intent.putExtra("username", username);
            intent.putStringArrayListExtra("interests", selectedInterests);
            startActivity(intent);
        });
    }
}