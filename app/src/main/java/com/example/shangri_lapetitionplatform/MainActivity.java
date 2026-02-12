package com.example.shangri_lapetitionplatform;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Declare buttons
    private Button btnPetitionerLogin;
    private Button btnPetitionerSignUp;
    private Button btnCommitteeLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        btnPetitionerLogin = findViewById(R.id.btnPetitionerLogin);
        btnPetitionerSignUp = findViewById(R.id.btnPetitionerSignUp);
        btnCommitteeLogin = findViewById(R.id.btnCommitteeLogin);

        // Set click listeners for buttons
        btnPetitionerLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Petitioner Login Activity
                Intent intent = new Intent(MainActivity.this, PetitionerLoginActivity.class);
                startActivity(intent);
            }
        });

        btnPetitionerSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Petitioner Sign Up Activity
                Intent intent = new Intent(MainActivity.this, PetitionerSignUpActivity.class);
                startActivity(intent);
            }
        });

        btnCommitteeLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Petitions Committee Login Activity
                Intent intent = new Intent(MainActivity.this, CommitteeLoginActivity.class);
                startActivity(intent);
            }
        });
    }
}
