package com.example.shangri_lapetitionplatform;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class CommitteeDashboardActivity extends AppCompatActivity {

    private LinearLayout petitionListLayout;
    private DatabasePetition databasePetition;
    private Button setThresholdButton;
    private EditText thresholdInput;
    private int signatureThreshold = 50; // Default threshold

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_committee_dashboard);

        petitionListLayout = findViewById(R.id.petitionListLayout);
        setThresholdButton = findViewById(R.id.setThresholdButton);
        thresholdInput = findViewById(R.id.signatureThresholdField);

        // Initialize the database
        databasePetition = new DatabasePetition(this);

        // Load all petitions
        loadPetitions();

        // Set Signature Threshold Button
        setThresholdButton.setOnClickListener(v -> {
            String thresholdStr = thresholdInput.getText().toString().trim();
            if (!thresholdStr.isEmpty()) {
                signatureThreshold = Integer.parseInt(thresholdStr);
                Toast.makeText(this, "Signature threshold set to " + signatureThreshold, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please enter a valid threshold!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Method to load all petitions from the database
    private void loadPetitions() {
        Cursor cursor = databasePetition.getAllPetitions();
        petitionListLayout.removeAllViews(); // Clear existing views

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String petitionName = getStringFromCursor(cursor, DatabasePetition.COL_PETITION_NAME);
                String petitionDescription = getStringFromCursor(cursor, DatabasePetition.COL_PETITION_DESCRIPTION);
                String petitionDate = getStringFromCursor(cursor, DatabasePetition.COL_PETITION_DATE);
                String petitionStatus = getStringFromCursor(cursor, DatabasePetition.COL_PETITION_STATUS);

                final int petitionSignatures = getIntFromCursor(cursor, DatabasePetition.COL_PETITION_SIGNATURES);

                // Safe access to the petitionId column
                int petitionIdIndex = cursor.getColumnIndex(DatabasePetition.COL_ID);
                if (petitionIdIndex != -1) {
                    final int petitionId = cursor.getInt(petitionIdIndex);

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

                    // Write Response Button
                    Button writeResponseButton = new Button(this);
                    writeResponseButton.setText("Write Response");
                    writeResponseButton.setOnClickListener(v -> {
                        if (petitionSignatures >= signatureThreshold) {
                            openResponseDialog(petitionName);
                        } else {
                            Toast.makeText(this, "This petition has not reached the required signature threshold!", Toast.LENGTH_SHORT).show();
                        }
                    });
                    petitionItem.addView(writeResponseButton);

                    // Add petition item to the layout
                    petitionListLayout.addView(petitionItem);

                } else {
                    // Handle the case where the petition ID column is missing
                    Toast.makeText(this, "Error: Petition ID column is missing.", Toast.LENGTH_SHORT).show();
                }

            } while (cursor.moveToNext());
            cursor.close();
        }
    }

    // Method to open a dialog to write a response
    private void openResponseDialog(String petitionName) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Write Response for " + petitionName);

        final EditText input = new EditText(this);
        input.setHint("Enter your response");
        builder.setView(input);

        builder.setPositiveButton("Submit", (dialog, which) -> {
            String response = input.getText().toString().trim();
            if (!response.isEmpty()) {
                // Save response logic here (e.g., update the petition record)
                Toast.makeText(this, "Response submitted for " + petitionName, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Response cannot be empty!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss());

        builder.show();
    }

    // Helper method to safely retrieve a String from cursor
    private String getStringFromCursor(Cursor cursor, String columnName) {
        int index = cursor.getColumnIndex(columnName);
        return index != -1 ? cursor.getString(index) : "N/A"; // or handle it as needed
    }

    // Helper method to safely retrieve an int from cursor
    private int getIntFromCursor(Cursor cursor, String columnName) {
        int index = cursor.getColumnIndex(columnName);
        return index != -1 ? cursor.getInt(index) : 0; // default to 0 if not found
    }
}
