package com.example.healxercise;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class welcome extends AppCompatActivity {
    TextView welcomeText;
    EditText inHeight, inWeight, inGender; //키, 몸무게, 성별을 입력받는다
    ConstraintLayout dataLayer;
    int touched = 0; //터치횟수

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.welcomepage);
        welcomeText = findViewById(R.id.welcomeTextFirst);
        inHeight = findViewById(R.id.inputHeight);
        inWeight = findViewById(R.id.inputWeight);
        inGender = findViewById(R.id.inputGender);
        dataLayer = findViewById(R.id.dataInputLayout);

        dataLayer.setAlpha(0.0f);

        //첫번째 텍스트를 클릭 시 애니메이션 작동
        welcomeText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                welcomeText.animate().alpha(0.0f).setDuration(1000);
                Handler handler = new Handler(); //애니메이션에 딜레이를 넣어주는 핸들러
                if (touched == 0) { //첫 터치 시
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            welcomeText.setText("회원님의\n건강관리를 위해");
                            welcomeText.animate().alpha(1.0f).setDuration(1000);
                        }
                    }, 1000);
                    touched = 1;
                } else if (touched == 1) { //두번째 터치 시
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            welcomeText.setText("데이터를\n입력받겠습니다");
                            welcomeText.animate().alpha(1.0f).setDuration(1000);
                        }
                    }, 1000);
                    touched = 2;
                } else { //세번째 터치 시 데이터 입력
                    welcomeText.setEnabled(false); //환영문구 비활성화
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            dataLayer.animate().alpha(1.0f).setDuration(1000); //데이터입력 뷰 활성화
                        }
                    }, 1000);
                    inHeight.setEnabled(true);
                    inHeight.setEnabled(true);
                    inGender.setEnabled(true);
                }
            }
        });
    }

}

