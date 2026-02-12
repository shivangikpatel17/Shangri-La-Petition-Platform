package com.example.shangri_lapetitionplatform;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabasePetition extends SQLiteOpenHelper {

    // Database Information
    private static final String DATABASE_NAME = "petitions.db";
    private static final int DATABASE_VERSION = 2; // Increment the version number

    // Table Name
    private static final String PETITIONS_TABLE_NAME = "petitions";

    // Columns
    public static final String COL_ID = "id";
    public static final String COL_PETITION_NAME = "name";
    public static final String COL_PETITION_DESCRIPTION = "description";
    public static final String COL_PETITION_DATE = "date";
    public static final String COL_PETITION_STATUS = "status";
    public static final String COL_PETITION_SIGNATURES = "signatures"; // New column for signatures

    public DatabasePetition(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create the petitions table
        String createTableQuery = "CREATE TABLE " + PETITIONS_TABLE_NAME + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_PETITION_NAME + " TEXT, "
                + COL_PETITION_DESCRIPTION + " TEXT, "
                + COL_PETITION_DATE + " TEXT, "
                + COL_PETITION_STATUS + " TEXT, "
                + COL_PETITION_SIGNATURES + " INTEGER DEFAULT 0)"; // Include signatures column with default value
        db.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Add the signatures column if upgrading from an older version
            db.execSQL("ALTER TABLE " + PETITIONS_TABLE_NAME + " ADD COLUMN " + COL_PETITION_SIGNATURES + " INTEGER DEFAULT 0");
        }
    }

    // Method to insert a new petition
    public boolean insertPetition(String name, String description, String date, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_PETITION_NAME, name);
        contentValues.put(COL_PETITION_DESCRIPTION, description);
        contentValues.put(COL_PETITION_DATE, date);
        contentValues.put(COL_PETITION_STATUS, status);
        contentValues.put(COL_PETITION_SIGNATURES, 0); // Default signatures to 0

        long result = db.insert(PETITIONS_TABLE_NAME, null, contentValues);
        db.close();
        return result != -1; // Return true if insertion is successful
    }

    // Method to get all petitions
    public Cursor getAllPetitions() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + PETITIONS_TABLE_NAME, null);
    }

    // Method to update signatures for a petition
    public boolean updateSignatures(int petitionId, int newSignatures) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_PETITION_SIGNATURES, newSignatures);

        int result = db.update(PETITIONS_TABLE_NAME, contentValues, COL_ID + "=?", new String[]{String.valueOf(petitionId)});
        db.close();
        return result > 0; // Return true if update is successful
    }
}
