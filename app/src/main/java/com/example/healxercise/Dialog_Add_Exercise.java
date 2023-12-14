package com.example.healxercise;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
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
import androidx.core.content.ContextCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;

public class Dialog_Add_Exercise extends AppCompatActivity {
    EditText exerNameEdit, inputCount, inputKilogram;
    EditText exerDetailTV;
    ImageButton addSetBtn, timer, closeDialog;
    ScrollView scroll;

    private DatabaseReference mDatabaseRef; //실시간

    Button addExerciseBtn, resetExerciseBtn;
    String exerTotalTxt = "";

    int setCount = 0;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_add_exercise);

        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");

        exerNameEdit = findViewById(R.id.exerName_edit);
        inputCount = findViewById(R.id.inputCount);
        inputKilogram = findViewById(R.id.inputKilogram);
        exerDetailTV = findViewById(R.id.exer_detailTV);
        addSetBtn = findViewById(R.id.addSetBtn);
        timer = findViewById(R.id.timer);
        closeDialog = findViewById(R.id.close_dialog);
        scroll = findViewById(R.id.scroll);
        addExerciseBtn = findViewById(R.id.addExerciseBtn);
        resetExerciseBtn = findViewById(R.id.resetExerciseBtn);

        long now = System.currentTimeMillis();
        Date date = new Date(now);
        SimpleDateFormat theDate = new SimpleDateFormat("yyyy-MM-dd");

        exerDetailTV.setText(exerTotalTxt);

        addSetBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String userInput_Count = inputCount.getText().toString();
                String userInput_Kilogram = inputKilogram.getText().toString();
                if (userInput_Count.equals("")) {
                    Toast.makeText(Dialog_Add_Exercise.this, "횟수를 입력해주세요.", Toast.LENGTH_SHORT).show();
                } else if (!isNumeric(userInput_Count) || !isNumeric(userInput_Kilogram)) {
                    Toast.makeText(Dialog_Add_Exercise.this, "숫자를 입력해주세요.", Toast.LENGTH_SHORT).show();
                } else if (Integer.parseInt(userInput_Kilogram) == 0 && Integer.parseInt(userInput_Count) != 0) {
                    exerTotalTxt += (++setCount + " 세트 " + userInput_Count + " 회\n");
                    exerDetailTV.setText(exerTotalTxt);
                    exerDetailTV.setSelection(exerDetailTV.getText().length());
                    scroll.fullScroll(ScrollView.FOCUS_DOWN);
                } else if (Integer.parseInt(userInput_Kilogram) == 0 && Integer.parseInt(userInput_Count) == 0) {
                    exerTotalTxt += (++setCount + " 세트  분  km/h\n");
                    exerDetailTV.setText(exerTotalTxt);
                    exerDetailTV.setSelection(exerDetailTV.getText().length());
                    scroll.fullScroll(ScrollView.FOCUS_DOWN);
                } else if (Integer.parseInt(userInput_Kilogram) != 0 && Integer.parseInt(userInput_Count) == 0) {
                    Toast.makeText(Dialog_Add_Exercise.this, "횟수를 입력해주세요.", Toast.LENGTH_SHORT).show();
                } else {
                    exerTotalTxt += (++setCount + " 세트 " + userInput_Count + " 회 " + userInput_Kilogram + " Kg\n");
                    exerDetailTV.setText(exerTotalTxt);
                    exerDetailTV.setSelection(exerDetailTV.getText().length());
                    scroll.fullScroll(ScrollView.FOCUS_DOWN);
                }

            }
        });
        addExerciseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //String exerDate = theDate.format(date);
                String exerDate = ExerciseRecodeActivity.fullDate;

                if (exerNameEdit.getText().toString().equals("") || exerDetailTV.getText().toString().equals("")) {
                    Toast.makeText(Dialog_Add_Exercise.this, "운동과 운동 내용을 입력해주세요.", Toast.LENGTH_SHORT).show();
                } else {

                    AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(Dialog_Add_Exercise.this, R.style.AlertDialogCustom));
                    builder.setMessage("운동을 기록하시겠습니까?"); // 다이얼로그 메시지 설정
                    builder.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            UserExercise userExercise = new UserExercise();
                            userExercise.setName(exerNameEdit.getText().toString());
                            userExercise.setDetail(exerDetailTV.getText().toString());
                            //userExercise.setDetail(exerTotalTxt);

                            mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("UserExercise").child(exerDate).child(exerNameEdit.getText().toString()).setValue(userExercise);
                            finish();
                        }
                    });

                    builder.setNegativeButton("취소", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });
                    builder.show();
                }
            }
        });
        resetExerciseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(Dialog_Add_Exercise.this, R.style.AlertDialogCustom));
                builder.setMessage("운동 내용을 초기화 하시겠습니까?"); // 다이얼로그 메시지 설정
                builder.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        exerDetailTV.setText("");
                        inputKilogram.setText("");
                        inputCount.setText("");
                        setCount = 0;
                        exerTotalTxt = "";
                    }
                });

                builder.setNegativeButton("취소", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                builder.show();
            }
        });
        exerDetailTV.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    //포커스가 활성화 된 상태
                    exerDetailTV.setBackgroundTintList(ContextCompat.getColorStateList(getApplicationContext(), R.color.white));
                }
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