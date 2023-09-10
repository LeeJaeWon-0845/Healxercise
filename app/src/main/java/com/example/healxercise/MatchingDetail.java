package com.example.healxercise;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MatchingDetail extends AppCompatActivity {
    Button joinBtn;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.matching_detail);

        joinBtn = findViewById(R.id.meetJoin);

        joinBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder =new AlertDialog.Builder(MatchingDetail.this);
                AlertDialog dialog = builder.setMessage("신청되었습니다!")
                        .setNegativeButton("확인", null).create();
                dialog.show();
            }
        });
    }
}
