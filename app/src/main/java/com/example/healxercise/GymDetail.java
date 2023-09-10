package com.example.healxercise;

import android.os.Bundle;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class GymDetail extends AppCompatActivity {

    TextView name, rep, add, num, dis, exp, time;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.gym_detail);

        name = findViewById(R.id.gymDetailName);
        rep = findViewById(R.id.gymDetailRep);
        add = findViewById(R.id.gymDetailAdd);
        num = findViewById(R.id.gymDetailNumber);
        dis = findViewById(R.id.gymDetailDistance);
        exp = findViewById(R.id.gymExplain);
        time = findViewById(R.id.gymTime);

        name.setText("명지 슈퍼보이짐");
        rep.setText("5.0");
        add.setText("서대문구 가좌로 145번길 46");
        num.setText("010-5949-xxxx");
        dis.setText("2.1km");
        exp.setText("#홍은동 최대 규모 헬스장" +
                "\n#홍은동 유일 365일 운영" +
                "\n#홍은동 유일 런닝머신 최대 보유" +
                "\n#프리미엄 기구 최대 보유" +
                "\n#평일 24시간 운영");

        time.setText("운영시간" +
                "\n[평일] 00:00~24:00" +
                "\n[주말] 10:00~20:00" +
                "\n[공휴일 10:00~20:00");
    }
}
