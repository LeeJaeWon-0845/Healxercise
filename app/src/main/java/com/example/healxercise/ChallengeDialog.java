package com.example.healxercise;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class ChallengeDialog extends AppCompatActivity {

    private LinearLayout ClickedLayout_ch;

    private Context context;

    private Button startChallengeBtn;

    public void onResume() {
        super.onResume();
    }


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.challeng_dalog);


        //Button startchall = findViewById(R.id.startchall);
        LinearLayout Linear_situp = findViewById(R.id.Linear_situp);
        LinearLayout Linear_squat = findViewById(R.id.Linear_squat);
        LinearLayout Linear_pushup = findViewById(R.id.Linear_pushup);

        RadioGroup radioGroupOptions = findViewById(R.id.radioGroupOptions);
        RadioButton daysoption1 = findViewById(R.id.daysoption1);

        Button startChallengeBtn = findViewById(R.id.startchall);

        daysoption1.setChecked(true);

        ClickedLayout_ch = Linear_situp;
        Linear_situp.setBackgroundResource(R.drawable.select_item);

        Linear_situp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(Linear_situp);
            }
        });

        Linear_squat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(Linear_squat);
            }
        });
        Linear_pushup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(Linear_pushup);
            }
        });

        radioGroupOptions.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.daysoption1) {
                    Toast.makeText(getApplicationContext(), "7일 선택", Toast.LENGTH_SHORT).show();
                } else if (checkedId == R.id.daysoption2) {
                    Toast.makeText(getApplicationContext(), "30일 선택", Toast.LENGTH_SHORT).show();
                } else if (checkedId == R.id.daysoption3) {
                    Toast.makeText(getApplicationContext(), "100일 선택", Toast.LENGTH_SHORT).show();
                }
            }
        });

        /*startchall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                //Intent intent = new Intent(getApplicationContext(), ChallengeFragment.class);
                //startActivity(intent);
                // 다이얼로그 창닫기
            }
        });*/
        startChallengeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }


    public void changeBackground(LinearLayout clickedLayout) {
        if (ClickedLayout_ch != null) {
            ClickedLayout_ch.setBackgroundResource(R.drawable.unselect_item);
        }
        clickedLayout.setBackgroundResource(R.drawable.select_item);

        ClickedLayout_ch = clickedLayout;
    }
}
