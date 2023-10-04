package com.example.healxercise;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class Recode extends AppCompatActivity {
    static int selectyear, selectmonth, selectday;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.recode);

        CalendarView cal = (CalendarView) findViewById(R.id.cal);
        TextView selectdate = (TextView) findViewById(R.id.selectdate);
        TextView foodbtn = (TextView) findViewById(R.id.foodbtn);
        TextView exercisebtn = (TextView) findViewById(R.id.exercisebtn);

        selectdate.setText("날짜를 선택하세요");

        cal.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
                selectyear = year;
                selectmonth = month + 1;
                selectday = dayOfMonth;
                selectdate.setText(Integer.toString(selectyear) + "." + Integer.toString(selectmonth) + "." + Integer.toString(selectday));
            }
        });

        exercisebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ( selectdate.getText().equals("날짜를 선택하세요")){
                    Toast.makeText(getApplicationContext(), "날짜를 선택하세요", Toast.LENGTH_LONG).show();
                } else {
                    Intent intent = new Intent(getApplicationContext(), ExerciseRecodeActivity.class);
                    startActivity(intent);
                }
            }
        });

        foodbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ( selectdate.getText().equals("날짜를 선택하세요")){
                    Toast.makeText(getApplicationContext(), "날짜를 선택하세요", Toast.LENGTH_LONG).show();
                } else{
                    Intent intent = new Intent(getApplicationContext(), foodrecode.class);
                    startActivity(intent);
                }
            }
        });
    }
}
