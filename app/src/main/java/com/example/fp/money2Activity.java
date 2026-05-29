package com.example.fp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class money2Activity extends AppCompatActivity {
    TextView tv1,multi;
    EditText tv2;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_money2);

        tv2 = (EditText) findViewById(R.id.editTextText4);
        multi = findViewById(R.id.editTextTextMultiLine5);
        btnBack = findViewById(R.id.button5);


        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String a = tv2.getText().toString();
                String b = multi.getText().toString();
                Intent intent = new Intent(getApplicationContext(), calendarActivity.class);
                intent.putExtra("amount", a);
                intent.putExtra("description", b);
                startActivity(intent);
            }
        });
    }
}