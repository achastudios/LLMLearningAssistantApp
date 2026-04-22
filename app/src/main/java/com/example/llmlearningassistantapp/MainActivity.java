package com.example.llmlearningassistantapp;

// These imports are needed for activity actions
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

// This import is needed for AppCompatActivity
import androidx.appcompat.app.AppCompatActivity;

// This is the login screen activity
public class MainActivity extends AppCompatActivity {

    // These variables connect to the XML views
    private EditText etUsername, etPassword;
    private Button btnLogin, btnNeedAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the screen opens
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_main.xml
        setContentView(R.layout.activity_main);

        // These lines connect the Java variables to XML ids
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnNeedAccount = findViewById(R.id.btnNeedAccount);

        // This runs when the login button is clicked
        btnLogin.setOnClickListener(v -> {

            // These lines get the entered text
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // This checks if username is empty
            if (TextUtils.isEmpty(username)) {
                Toast.makeText(this, "Please enter username", Toast.LENGTH_SHORT).show();
                return;
            }

            // This checks if password is empty
            if (TextUtils.isEmpty(password)) {
                Toast.makeText(this, "Please enter password", Toast.LENGTH_SHORT).show();
                return;
            }

            // This opens the dashboard directly using dummy login logic
            Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
        });

        // This opens the sign up screen
        btnNeedAccount.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignupActivity.class);
            startActivity(intent);
        });
    }
}