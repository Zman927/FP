package com.example.fp;


import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.util.Log;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;

public class moneyActivity extends AppCompatActivity {
    TextView tv1, multi;
    EditText tv2;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_money);

        tv2 = (EditText) findViewById(R.id.editTextText);
        multi = (EditText) findViewById(R.id.editTextTextMultiLine);  // 수정: multi는 EditText로 가정
        btnBack = (Button) findViewById(R.id.button3);


        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get user input from EditText
                String a = tv2.getText().toString(); // Amount
                String b = multi.getText().toString(); // Description

                // Validate input to ensure it's not empty
                if (a.isEmpty() || b.isEmpty()) {
                    Toast.makeText(moneyActivity.this, "Please enter both amount and description", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Create an instance of the database helper
                DBHelper dbHelper = new DBHelper(moneyActivity.this);
                SQLiteDatabase db = dbHelper.getWritableDatabase();

                // Insert data into the database
                ContentValues values = new ContentValues();
                values.put("date", "2024-12-13"); // Current date or a selected date, use Date object if needed
                values.put("inout", 1); // 1 for income, 2 for expense (can be dynamic)
                values.put("type", b); // Description as type
                values.put("amount", Integer.parseInt(a)); // Convert amount to integer

                // Insert into the table
                long rowId = db.insert("money_mgr", null, values);

                // Log the row ID and inserted data
                if (rowId != -1) {
                    Log.d("MoneyActivity", "Data inserted successfully with Row ID: " + rowId);
                    Log.d("MoneyActivity", "Amount: " + a);
                    Log.d("MoneyActivity", "Description: " + b);
                } else {
                    Log.d("MoneyActivity", "Data insertion failed");
                }

                // Close the database after insertion
                db.close();

                // Navigate to the next activity and pass the input data
                Intent intent = new Intent(moneyActivity.this, calendarActivity.class);
                intent.putExtra("amount", a);
                intent.putExtra("description", b);
                startActivity(intent);
            }
        });

    }
}
