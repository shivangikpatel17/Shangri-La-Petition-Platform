package com.example.shangri_lapetitionplatform;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

public class PetitionDashboardActivity extends AppCompatActivity {

    private Button createPetitionButton, logoutButton;
    private LinearLayout petitionListLayout;
    private DatabasePetition databasePetition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_petition_dashboard);

        createPetitionButton = findViewById(R.id.createPetitionButton);
        logoutButton = findViewById(R.id.logoutButton);
        petitionListLayout = findViewById(R.id.petitionListLayout);

        // Initialize the database
        databasePetition = new DatabasePetition(this);

        // Load the petitions
        loadPetitions();

        // Create New Petition Button
        createPetitionButton.setOnClickListener(v -> {
            Intent intent = new Intent(PetitionDashboardActivity.this, CreatePetitionActivity.class);
            startActivity(intent);
        });

        // Logout Button
        logoutButton.setOnClickListener(v -> {
            // Handle logout logic here
            Toast.makeText(PetitionDashboardActivity.this, "Logged out!", Toast.LENGTH_SHORT).show();
            // Redirect to Login Activity
            Intent intent = new Intent(PetitionDashboardActivity.this, PetitionerLoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    // Method to load all petitions from the database
    private void loadPetitions() {
        Cursor cursor = databasePetition.getAllPetitions();
        petitionListLayout.removeAllViews(); // Clear existing views

        if (cursor != null && cursor.moveToFirst()) {
            do {
                try {
                    // Retrieve column data
                    String petitionName = cursor.getString(cursor.getColumnIndexOrThrow(DatabasePetition.COL_PETITION_NAME));
                    String petitionDescription = cursor.getString(cursor.getColumnIndexOrThrow(DatabasePetition.COL_PETITION_DESCRIPTION));
                    String petitionDate = cursor.getString(cursor.getColumnIndexOrThrow(DatabasePetition.COL_PETITION_DATE));
                    String petitionStatus = cursor.getString(cursor.getColumnIndexOrThrow(DatabasePetition.COL_PETITION_STATUS));
                    final int petitionSignatures = cursor.getInt(cursor.getColumnIndexOrThrow(DatabasePetition.COL_PETITION_SIGNATURES));
                    final int petitionId = cursor.getInt(cursor.getColumnIndexOrThrow(DatabasePetition.COL_ID));

                    // Create petition item layout
                    LinearLayout petitionItem = new LinearLayout(this);
                    petitionItem.setOrientation(LinearLayout.VERTICAL);
                    petitionItem.setPadding(10, 10, 10, 10);

                    // Petition title
                    TextView petitionTitle = new TextView(this);
                    petitionTitle.setText("Name: " + petitionName);
                    petitionTitle.setTextSize(16);
                    petitionItem.addView(petitionTitle);

                    // Petition description
                    TextView petitionDescriptionText = new TextView(this);
                    petitionDescriptionText.setText("Description: " + petitionDescription);
                    petitionDescriptionText.setTextSize(14);
                    petitionItem.addView(petitionDescriptionText);

                    // Petition date
                    TextView petitionDateText = new TextView(this);
                    petitionDateText.setText("Date: " + petitionDate);
                    petitionDateText.setTextSize(14);
                    petitionItem.addView(petitionDateText);

                    // Petition status
                    TextView petitionStatusText = new TextView(this);
                    petitionStatusText.setText("Status: " + petitionStatus);
                    petitionStatusText.setTextSize(14);
                    petitionItem.addView(petitionStatusText);

                    // Petition signatures
                    TextView petitionSignaturesText = new TextView(this);
                    petitionSignaturesText.setText("Signatures: " + petitionSignatures);
                    petitionSignaturesText.setTextSize(14);
                    petitionItem.addView(petitionSignaturesText);

                    // Sign petition button
                    Button signPetitionButton = new Button(this);
                    signPetitionButton.setText("Sign Petition");
                    signPetitionButton.setTextSize(16);
                    signPetitionButton.setOnClickListener(v -> {
                        // Increment the signature count
                        int newSignatures = petitionSignatures + 1;

                        boolean updateSuccess = databasePetition.updateSignatures(petitionId, newSignatures);
                        if (updateSuccess) {
                            Toast.makeText(PetitionDashboardActivity.this, "Petition signed! Total signatures: " + newSignatures, Toast.LENGTH_SHORT).show();
                            loadPetitions(); // Refresh the petition list to show updated signatures
                        } else {
                            Toast.makeText(PetitionDashboardActivity.this, "Failed to sign petition.", Toast.LENGTH_SHORT).show();
                        }
                    });
                    petitionItem.addView(signPetitionButton);

                    // Add this petition item to the layout
                    petitionListLayout.addView(petitionItem);

                } catch (IllegalArgumentException e) {
                    Log.e("PetitionDashboard", "Column not found: " + e.getMessage());
                }
            } while (cursor.moveToNext());
            cursor.close();
        } else {
            // No petitions available
            TextView noPetitionsText = new TextView(this);
            noPetitionsText.setText("No petitions available.");
            noPetitionsText.setTextSize(16);
            noPetitionsText.setTextColor(getResources().getColor(android.R.color.darker_gray));
            petitionListLayout.addView(noPetitionsText);
        }
    }
}
