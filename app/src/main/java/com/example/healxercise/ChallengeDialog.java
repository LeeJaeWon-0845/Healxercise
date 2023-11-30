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

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class ChallengeDialog extends AppCompatActivity {

    private LinearLayout ClickedLayout_ch;
    private LinearLayout outsideLayout;

    private Context context;

    private Button startChallengeBtn;
    private FirebaseAuth mFirebaseAuth; //파이어베이스 인증
    private DatabaseReference mDatabaseRef; //실시간

    public void onResume() {
        super.onResume();
    }


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.challeng_dalog);

        mFirebaseAuth = FirebaseAuth.getInstance();
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");


        //Button startchall = findViewById(R.id.startchall);
        LinearLayout Linear_situp = findViewById(R.id.Linear_situp);
        LinearLayout Linear_squat = findViewById(R.id.Linear_squat);
        LinearLayout Linear_pushup = findViewById(R.id.Linear_pushup);

        outsideLayout = findViewById(R.id.outsideLayout);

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
                ChallengeFragment.challType = 1;
            }
        });

        Linear_squat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(Linear_squat);
                ChallengeFragment.challType = 2;
            }
        });
        Linear_pushup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(Linear_pushup);
                ChallengeFragment.challType = 3;
            }
        });

        radioGroupOptions.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.daysoption1) {
                    Toast.makeText(getApplicationContext(), "7일 선택", Toast.LENGTH_SHORT).show();
                    ChallengeFragment.challDate = 7;
                } else if (checkedId == R.id.daysoption2) {
                    Toast.makeText(getApplicationContext(), "30일 선택", Toast.LENGTH_SHORT).show();
                    ChallengeFragment.challDate = 30;
                } else if (checkedId == R.id.daysoption3) {
                    Toast.makeText(getApplicationContext(), "100일 선택", Toast.LENGTH_SHORT).show();
                    ChallengeFragment.challDate = 100;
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
        String u_nickname = "jaewon";
        startChallengeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseUser user = mFirebaseAuth.getCurrentUser();

                UserChallenge account = new UserChallenge();
                //account.setNickname(u_nickname);
                account.setChallType(ChallengeFragment.challType);
                account.setCurrentCount(0);
                account.setProgressDate(0);
                account.setTotalDate(ChallengeFragment.challDate);

                // setValue : db에 insert
                mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("Challenge").setValue(account);
                finish();
            }
        });
        outsideLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ChallengeDialog.this, MainPage.class);
                startActivity(intent);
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
