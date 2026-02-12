package com.example.shangri_lapetitionplatform;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CreatePetitionActivity extends AppCompatActivity {

    private EditText petitionNameField, petitionDescriptionField, petitionDateField;
    private Spinner petitionStatusSpinner;
    private Button submitPetitionButton;
    private DatabasePetition databasePetition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_petition);

        petitionNameField = findViewById(R.id.petitionNameField);
        petitionDescriptionField = findViewById(R.id.petitionDescriptionField);
        petitionDateField = findViewById(R.id.petitionDateField);
        petitionStatusSpinner = findViewById(R.id.petitionStatusSpinner);
        submitPetitionButton = findViewById(R.id.createPetitionButton);

        // Initialize the database
        databasePetition = new DatabasePetition(this);

        // Set up the spinner with "Open" and "Closed" options
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.petition_status_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        petitionStatusSpinner.setAdapter(adapter);

        // Set the click listener for the submit button
        submitPetitionButton.setOnClickListener(v -> {
            String petitionName = petitionNameField.getText().toString().trim();
            String petitionDescription = petitionDescriptionField.getText().toString().trim();
            String petitionDate = petitionDateField.getText().toString().trim();
            String petitionStatus = petitionStatusSpinner.getSelectedItem().toString();  // Get selected status

            if (petitionName.isEmpty() || petitionDescription.isEmpty() || petitionDate.isEmpty() || petitionStatus.isEmpty()) {
                Toast.makeText(CreatePetitionActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                boolean isInserted = databasePetition.insertPetition(petitionName, petitionDescription, petitionDate, petitionStatus);
                if (isInserted) {
                    Toast.makeText(CreatePetitionActivity.this, "Petition Created!", Toast.LENGTH_SHORT).show();
                    finish(); // Close activity and return to the dashboard
                } else {
                    Toast.makeText(CreatePetitionActivity.this, "Error creating petition", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
