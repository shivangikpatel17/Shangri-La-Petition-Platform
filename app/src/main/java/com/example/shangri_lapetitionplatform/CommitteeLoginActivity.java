package com.example.shangri_lapetitionplatform;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CommitteeLoginActivity extends AppCompatActivity {

    private EditText emailField, passwordField;
    private Button loginButton;

    // Default credentials
    private static final String ADMIN_EMAIL = "admin@petition.parliament.sr";
    private static final String ADMIN_PASSWORD = "2025%shangrila";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_committee_login);

        // Initialize UI components
        emailField = findViewById(R.id.emailField);
        passwordField = findViewById(R.id.passwordField);
        loginButton = findViewById(R.id.loginButton);

        // Set login button click listener
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailField.getText().toString().trim();
                String password = passwordField.getText().toString().trim();

                // Validate credentials
                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(CommitteeLoginActivity.this, "Please enter both email and password.", Toast.LENGTH_SHORT).show();
                } else if (email.equals(ADMIN_EMAIL) && password.equals(ADMIN_PASSWORD)) {
                    // Successful login
                    Toast.makeText(CommitteeLoginActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(CommitteeLoginActivity.this, CommitteeDashboardActivity.class);
                    startActivity(intent);
                    finish(); // Close the login activity
                } else {
                    // Invalid credentials
                    Toast.makeText(CommitteeLoginActivity.this, "Invalid email or password.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
