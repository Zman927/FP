package com.example.fp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Date;
import java.util.Locale;

public class calendarActivity extends AppCompatActivity {
    Button btn;
    CalendarView cal;
    TextView tv1;
    String selectedDate ="";
    LocalDate date1; DayOfWeek dayOfWeek;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calendar);

        // Get data passed from moneyActivity
        Intent intent = getIntent();
        String amount = intent.getStringExtra("amount");
        String description = intent.getStringExtra("description");

        // You can now use the amount and description as needed

        btn = (Button) findViewById(R.id.button4);
        cal = (CalendarView) findViewById(R.id.calendarView);
        tv1 = (TextView) findViewById(R.id.textView3);

        Date currentDate = new Date();
        SimpleDateFormat format = new SimpleDateFormat(" yyyy-MM-dd", Locale.getDefault());
        selectedDate = format.format(currentDate);
        tv1.setText(selectedDate);
        cal.setVisibility(View.INVISIBLE);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (cal.getVisibility() == View.VISIBLE) {
                    // 현재 visible 상태라면 invisible로 변경
                    cal.setVisibility(View.INVISIBLE);
                } else {
                    // 현재 invisible 상태라면 visible로 변경
                    cal.setVisibility(View.VISIBLE);
                }
            }
        });

        cal.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView calendarView, int year, int month, int dayOfMonth) {
                String selectedDate = year + "-" + (month + 1) + "-" + dayOfMonth;
                tv1.setText(selectedDate);

                Intent intent = new Intent(getApplicationContext(), choiceActivity.class);
                intent.putExtra("selectedDate", selectedDate);
                startActivity(intent);
            }
        });
    }
}