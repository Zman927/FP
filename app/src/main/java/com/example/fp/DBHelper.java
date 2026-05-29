package com.example.fp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME="mydb2";
    private static final int DATABASE_VERSION=1;  //숫자를 증가, onUpgrade호출

    public DBHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE money_mgr ( " +
                "_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "date DATETIME," +
                "inout INTEGER," +
                "type TEXT," +  // Changed to TEXT to allow longer descriptions
                "amount INTEGER);";
        db.execSQL(query);
        // Test data
        db.execSQL("INSERT INTO money_mgr (date, inout, type, amount) values('2024-11-09', 1, 'Arbitrary Income', 500000)");
        db.execSQL("INSERT INTO money_mgr (date, inout, type, amount) values('2024-11-18', 2, 'Food Expenses', 120000)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS money_mgr");
        onCreate(db);
    }

}

