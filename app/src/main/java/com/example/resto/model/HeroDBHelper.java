package com.example.resto.model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class HeroDBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "heroes.db";
    private static final int SCHEMA_VERSION = 1;

    // EXACT field names matching Hero class
    public static final String TABLE_HEROES = "heroes";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_CLASS = "Class";        // Capital C
    public static final String COLUMN_POWERLEVEL = "PowerLevel"; // No underscore
    public static final String COLUMN_GUILD = "Guild";
    public static final String COLUMN_TANK = "Tank";
    public static final String COLUMN_HEALER = "Healer";
    public static final String COLUMN_DPS = "DPS";

    public HeroDBHelper(Context context) {
        super(context, DATABASE_NAME, null, SCHEMA_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableSQL = "CREATE TABLE " + TABLE_HEROES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NAME + " TEXT NOT NULL, " +
                COLUMN_CLASS + " TEXT, " +
                COLUMN_POWERLEVEL + " TEXT, " +
                COLUMN_GUILD + " TEXT, " +
                COLUMN_TANK + " INTEGER DEFAULT 0, " +
                COLUMN_HEALER + " INTEGER DEFAULT 0, " +
                COLUMN_DPS + " INTEGER DEFAULT 0" +
                ");";

        db.execSQL(createTableSQL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HEROES + ";");
        onCreate(db);
    }
}