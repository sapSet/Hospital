package com.example.hospital;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Имя базы данных и версии
    private static final String DATABASE_NAME = "appointments.db";
    private static final int DATABASE_VERSION = 1;

    // Имя таблицы и столбцы
    public static final String TABLE_NAME = "appointments";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_DATE = "date";  // дата (int, в формате YYYYMMDD)
    public static final String COLUMN_TIME = "time";  // время (int, в формате HHMM)
    public static final String COLUMN_DOCTOR_NAME = "doctor_name";
    public static final String COLUMN_PATIENT_NAME = "patient_name";
    public static final String COLUMN_SNILS = "SNILS";

    // SQL для создания таблицы
    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_DATE + " INTEGER NOT NULL, " +
                    COLUMN_TIME + " INTEGER NOT NULL, " +
                    COLUMN_DOCTOR_NAME + " TEXT NOT NULL, " +
                    COLUMN_PATIENT_NAME + " TEXT NOT NULL, " +
                    COLUMN_SNILS + " TEXT NOT NULL" +
                    ");";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
}
