package com.example.allexampleapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DatabaseHelper28 extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "biodata28.db";
    private static final int DATABASE_VERSION = 1;
    public static final String TABLE_NAME = "biodata";
    public static final String COL_ID = "nomor";
    public static final String COL_NAMA = "nama";
    public static final String COL_TGL = "tanggal_lahir";
    public static final String COL_JK = "jenis_kelamin";
    public static final String COL_ALAMAT = "alamat";
    public DatabaseHelper28(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAMA + " TEXT, " +
                COL_TGL + " TEXT, " +
                COL_JK + " TEXT, " +
                COL_ALAMAT + " TEXT)");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
}
