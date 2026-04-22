package com.example.llmlearningassistantapp;

// These imports are needed for activity actions
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

// This activity shows the generated task
public class TaskActivity extends AppCompatActivity {

    // These variables connect to the XML views
    private TextView tvTaskTitle, tvQuestion1, tvQuestion2;
    private RadioGroup rgQuestion1, rgQuestion2;
    private RadioButton rbQ1Option1, rbQ1Option2, rbQ1Option3;
    private RadioButton rbQ2Option1, rbQ2Option2, rbQ2Option3;
    private Button btnHintQ1, btnExplainQ1, btnSubmit;

    // These variables store quiz data
    private String username;
    private String question1Text;
    private String lessonIntro;
    private String correctAnswerQ1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the screen opens
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_task.xml
        setContentView(R.layout.activity_task);

        // These lines connect Java variables to XML ids
        tvTaskTitle = findViewById(R.id.tvTaskTitle);
        tvQuestion1 = findViewById(R.id.tvQuestion1);
        tvQuestion2 = findViewById(R.id.tvQuestion2);
        rgQuestion1 = findViewById(R.id.rgQuestion1);
        rgQuestion2 = findViewById(R.id.rgQuestion2);

        rbQ1Option1 = findViewById(R.id.rbQ1Option1);
        rbQ1Option2 = findViewById(R.id.rbQ1Option2);
        rbQ1Option3 = findViewById(R.id.rbQ1Option3);

        rbQ2Option1 = findViewById(R.id.rbQ2Option1);
        rbQ2Option2 = findViewById(R.id.rbQ2Option2);
        rbQ2Option3 = findViewById(R.id.rbQ2Option3);

        btnHintQ1 = findViewById(R.id.btnHintQ1);
        btnExplainQ1 = findViewById(R.id.btnExplainQ1);
        btnSubmit = findViewById(R.id.btnSubmit);

        // This gets passed data
        username = getIntent().getStringExtra("username");

        // This sets dummy task content
        tvTaskTitle.setText("Generated Task 1\nSmall Description for the generated Task");
        lessonIntro = "A stack follows the Last In, First Out principle. The last item added is the first item removed.";
        question1Text = "Which data structure follows the Last In, First Out rule?";
        correctAnswerQ1 = "Stack";

        tvQuestion1.setText("1. Question 1\n" + question1Text);
        tvQuestion2.setText("2. Question 2\nWhat does unit testing mainly focus on?");

        // These lines set the answer options
        rbQ1Option1.setText("Queue");
        rbQ1Option2.setText("Stack");
        rbQ1Option3.setText("Array");

        rbQ2Option1.setText("Testing the whole deployed system");
        rbQ2Option2.setText("Testing individual components");
        rbQ2Option3.setText("Testing only the user interface");

        // This opens results screen for hint
        btnHintQ1.setOnClickListener(v -> {
            Intent intent = new Intent(TaskActivity.this, ResultsActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("topic", "Data Structures");
            intent.putExtra("lessonIntro", lessonIntro);
            intent.putExtra("question", question1Text);
            intent.putExtra("selectedAnswer", "");
            intent.putExtra("correctAnswer", correctAnswerQ1);
            intent.putExtra("utility", "hint");
            startActivity(intent);
        });

        // This opens results screen for explain answer
        btnExplainQ1.setOnClickListener(v -> {

            // This gets the selected answer id for question 1
            int selectedId = rgQuestion1.getCheckedRadioButtonId();

            // This checks if the user selected an answer
            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer for Question 1", Toast.LENGTH_SHORT).show();
                return;
            }

            // This gets the selected radio button
            RadioButton selectedRadio = findViewById(selectedId);

            // This gets the selected answer text
            String selectedAnswer = selectedRadio.getText().toString();

            // This opens the results screen
            Intent intent = new Intent(TaskActivity.this, ResultsActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("topic", "Data Structures");
            intent.putExtra("lessonIntro", lessonIntro);
            intent.putExtra("question", question1Text);
            intent.putExtra("selectedAnswer", selectedAnswer);
            intent.putExtra("correctAnswer", correctAnswerQ1);
            intent.putExtra("utility", "explain");
            startActivity(intent);
        });

        // This opens the final result summary page
        btnSubmit.setOnClickListener(v -> {
            Intent intent = new Intent(TaskActivity.this, ResultsActivity.class);
            intent.putExtra("username", username);
            intent.putExtra("topic", "Assessment");
            intent.putExtra("lessonIntro", "Assessment completed");
            intent.putExtra("question", "Show my task results.");
            intent.putExtra("selectedAnswer", "Submitted");
            intent.putExtra("correctAnswer", "");
            intent.putExtra("utility", "results");
            startActivity(intent);
        });
    }
}