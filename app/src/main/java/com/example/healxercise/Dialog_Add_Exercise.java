package com.example.healxercise;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Calendar;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;

public class Dialog_Add_Exercise extends AppCompatActivity {
    EditText exerNameEdit, inputCount, inputKilogram;
    TextView exerDetailTV;
    ImageButton addSetBtn, timer, closeDialog;
    ScrollView scroll;

    Button addExerciseBtn, resetExerciseBtn;
    static String exerTotalTxt = "";

    int setCount = 0;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_add_exercise);

        exerNameEdit = findViewById(R.id.exerName_edit);
        inputCount = findViewById(R.id.inputCount);
        inputKilogram = findViewById(R.id.inputKilogram);
        exerDetailTV = findViewById(R.id.exer_detailTV);
        addSetBtn = findViewById(R.id.addSetBtn);
        timer = findViewById(R.id.timer);
        closeDialog = findViewById(R.id.close_dialog);
        scroll = findViewById(R.id.scroll);
        addExerciseBtn =findViewById(R.id.addExerciseBtn);
        resetExerciseBtn = findViewById(R.id.resetExerciseBtn);

        addSetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userInput_Count = inputCount.getText().toString();
                String userInput_Kilogram = inputKilogram.getText().toString();
                if (userInput_Count.equals("")) {
                    Toast.makeText(Dialog_Add_Exercise.this, "횟수를 입력해주세요.", Toast.LENGTH_SHORT).show();
                } else if (!isNumeric(userInput_Count) || !isNumeric(userInput_Kilogram)) {
                    Toast.makeText(Dialog_Add_Exercise.this, "숫자로 입력해주세요.", Toast.LENGTH_SHORT).show();
                } else {
                    exerTotalTxt += (++setCount+" 세트 " + userInput_Count + " 회 " + userInput_Kilogram + " Kg\n");
                    exerDetailTV.setText(exerTotalTxt);
                    scroll.fullScroll(ScrollView.FOCUS_DOWN);
                }

            }
        });
        addExerciseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
        resetExerciseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                exerDetailTV.setText("");
                inputKilogram.setText("");
                inputCount.setText("");
                setCount=0;
                exerTotalTxt="";
            }
        });
        closeDialog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        timer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Dialog timerDialog = new timerset(Dialog_Add_Exercise.this);
                timerDialog.show();
            }
        });

    }

    private boolean isNumeric(String str) {
        try {
            // Integer.parseInt를 시도해보고 예외가 발생하지 않으면 숫자로 간주
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            // 예외가 발생하면 숫자가 아님
            return false;
        }
    }
}