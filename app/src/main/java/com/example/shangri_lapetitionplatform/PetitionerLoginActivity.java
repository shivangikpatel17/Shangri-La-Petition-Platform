package com.example.shangri_lapetitionplatform;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PetitionerLoginActivity extends AppCompatActivity {

    private EditText emailField, passwordField;
    private Button loginButton;
    private TextView registerOption;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_petitioner_login); // Use updated XML layout

        // Initialize fields
        emailField = findViewById(R.id.emailField);
        passwordField = findViewById(R.id.passwordField);
        loginButton = findViewById(R.id.loginButton);
        registerOption = findViewById(R.id.registerOption); // Initialize register option

        // Initialize Database Helper
        databaseHelper = new DatabaseHelper(this);

        // Set click listener for the Login button
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailField.getText().toString().trim();
                String password = passwordField.getText().toString().trim();

                // Validation checks
                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(PetitionerLoginActivity.this, "Both fields are required!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Authenticate user
                if (authenticateUser(email, password)) {
                    Toast.makeText(PetitionerLoginActivity.this, "Login successful!", Toast.LENGTH_SHORT).show();
                    // Redirect to Petition Dashboard or Main Activity
                    Intent intent = new Intent(PetitionerLoginActivity.this, PetitionDashboardActivity.class);
                    startActivity(intent);
                    finish(); // Close the LoginActivity
                } else {
                    Toast.makeText(PetitionerLoginActivity.this, "Invalid email or password!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Set click listener for the Register option
        registerOption.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Redirect to RegistrationActivity
                Intent intent = new Intent(PetitionerLoginActivity.this, PetitionerSignUpActivity.class); // Updated to PetitionerSignUpActivity
                startActivity(intent);
                finish(); // Close the LoginActivity
            }
        });
    }

    // Method to authenticate user
    private boolean authenticateUser(String email, String password) {
        Cursor cursor = databaseHelper.getUserByEmail(email); // Get user by email
        if (cursor != null && cursor.moveToFirst()) {
            int emailIndex = cursor.getColumnIndex(DatabaseHelper.COL_EMAIL); // Ensure we get the correct column index
            int passwordIndex = cursor.getColumnIndex(DatabaseHelper.COL_PASSWORD); // Get password column

            if (emailIndex != -1 && passwordIndex != -1) {
                String storedEmail = cursor.getString(emailIndex);  // Get stored email
                String storedPassword = cursor.getString(passwordIndex); // Get stored password
                cursor.close();

                // Log for debugging purposes
                Log.d("PetitionerLoginActivity", "Stored Email: " + storedEmail + " | Input Email: " + email);
                Log.d("PetitionerLoginActivity", "Stored Password: " + storedPassword + " | Input Password: " + password);

                // Check if email and password match
                return email.equals(storedEmail) && password.equals(storedPassword);
            } else {
                cursor.close();
                Toast.makeText(this, "Error retrieving data", Toast.LENGTH_SHORT).show();
            }
        }
        return false; // Authentication failed
    }
}
