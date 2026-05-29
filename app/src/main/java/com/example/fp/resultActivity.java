package com.example.fp;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class resultActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MoneyAdapter adapter;
    private List<MoneyItem> moneyList = new ArrayList<>();
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DBHelper(this);

        // Fetch data from the database
        fetchDataFromDatabase();

        // Set up the adapter
        adapter = new MoneyAdapter(moneyList);
        recyclerView.setAdapter(adapter);
    }

    private void fetchDataFromDatabase() {
        // Query the database for all data
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery("SELECT * FROM money_mgr", null);

        if (cursor != null) {
            // Log column names to debug
            String[] columnNames = cursor.getColumnNames();
            for (String column : columnNames) {
                Log.d("DB Columns", "Column: " + column);
            }
        }

        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));
                    int inout = cursor.getInt(cursor.getColumnIndexOrThrow("inout"));
                    String type = cursor.getString(cursor.getColumnIndexOrThrow("type"));
                    int amount = cursor.getInt(cursor.getColumnIndexOrThrow("amount"));

                    // Create a new MoneyItem object and add it to the list
                    moneyList.add(new MoneyItem(date, inout, type, amount));
                } catch (IllegalArgumentException e) {
                    Log.e("Error", "Column not found: " + e.getMessage());
                }
            }
            cursor.close();
        } else {
            Toast.makeText(this, "No data found", Toast.LENGTH_SHORT).show();
        }
    }
}
