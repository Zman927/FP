package com.example.fp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    EditText check;
    Button btn;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        check = (EditText) findViewById(R.id.editTextTextPassword2);
        btn = (Button) findViewById(R.id.button2);
        Intent intent = getIntent();
        String n = intent.getStringExtra("pwd");

        btn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String input = check.getText().toString();
                if (input.equals(n)) {
                    Intent intent = new Intent(getApplicationContext(), calendarActivity.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(getApplicationContext(), "다시확인", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}