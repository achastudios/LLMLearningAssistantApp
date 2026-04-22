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

// This activity collects setup details
public class SignupActivity extends AppCompatActivity {

    // These variables connect to the XML views
    private EditText etUsername, etEmail, etConfirmEmail, etPassword, etConfirmPassword, etPhone;
    private Button btnCreateAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // This runs when the screen opens
        super.onCreate(savedInstanceState);

        // This connects this Java file to activity_signup.xml
        setContentView(R.layout.activity_signup);

        // These lines connect the Java variables to XML ids
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etConfirmEmail = findViewById(R.id.etConfirmEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etPhone = findViewById(R.id.etPhone);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);

        // This runs when the create account button is clicked
        btnCreateAccount.setOnClickListener(v -> {

            // These lines get the entered values
            String username = etUsername.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String confirmEmail = etConfirmEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            // This checks the fields
            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(email) || TextUtils.isEmpty(confirmEmail)
                    || TextUtils.isEmpty(password) || TextUtils.isEmpty(confirmPassword) || TextUtils.isEmpty(phone)) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // This checks the email confirmation
            if (!email.equals(confirmEmail)) {
                Toast.makeText(this, "Emails do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // This checks the password confirmation
            if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // This opens the interests screen
            Intent intent = new Intent(SignupActivity.this, InterestsActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
        });
    }
}