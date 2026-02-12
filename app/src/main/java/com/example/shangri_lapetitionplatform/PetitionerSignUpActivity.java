package com.example.shangri_lapetitionplatform;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PetitionerSignUpActivity extends AppCompatActivity {

    private EditText fullNameField, emailField, bioIdField, passwordField, dobField;
    private Button signUpButton;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_petitioner_sign_up); // Use the correct XML layout

        // Initialize fields
        fullNameField = findViewById(R.id.fullNameField);
        emailField = findViewById(R.id.emailField);
        bioIdField = findViewById(R.id.bioIdField);
        passwordField = findViewById(R.id.passwordField);
        dobField = findViewById(R.id.dobField); // Add DOB field
        signUpButton = findViewById(R.id.registerButton);

        // Initialize Database Helper
        databaseHelper = new DatabaseHelper(this);

        // Set click listener for the Sign-Up button
        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fullName = fullNameField.getText().toString().trim();
                String email = emailField.getText().toString().trim();
                String bioId = bioIdField.getText().toString().trim();
                String password = passwordField.getText().toString().trim();
                String dob = dobField.getText().toString().trim();

                // Validation checks
                if (fullName.isEmpty() || email.isEmpty() || bioId.isEmpty() || password.isEmpty() || dob.isEmpty()) {
                    Toast.makeText(PetitionerSignUpActivity.this, "All fields are required!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Check if bioId is alphanumeric
                if (!bioId.matches("[a-zA-Z0-9]+")) {
                    Toast.makeText(PetitionerSignUpActivity.this, "Bio ID must be alphanumeric!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Check if the email already exists
                if (databaseHelper.isEmailExists(email)) {
                    Toast.makeText(PetitionerSignUpActivity.this, "Email already registered!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Register user in the database
                boolean isInserted = databaseHelper.insertUser(fullName, email, bioId, password, dob);

                if (isInserted) {
                    Toast.makeText(PetitionerSignUpActivity.this, "Registration successful!", Toast.LENGTH_SHORT).show();
                    // Redirect to login page
                    finish(); // Close the Sign-Up Activity
                } else {
                    Toast.makeText(PetitionerSignUpActivity.this, "Registration failed. Please try again!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
