package com.example.healxercise;

import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Vibrator;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Sensorchall extends AppCompatActivity {
    TextView sitUpCountTV;
    //private int proximityCount ;
    //private int progressDate ;
    private DatabaseReference mDatabaseRef; //실시간
    private Vibrator vibrator;
    float proximityMaximumRange;
    ImageView backBtn, challImg;
    Button minusOneBtn, minusTenBtn, plusOneBtn, plusTenBtn, doneChall;

    private boolean isNear = false;

    SensorManager manager;
    Sensor proximity;
    //String u_nickname = "jaewon";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sensor_chall);

        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);

        sitUpCountTV = findViewById(R.id.sitUpCount);
        minusOneBtn = findViewById(R.id.minusOneBtn);
        minusTenBtn = findViewById(R.id.minusTenBtn);
        plusOneBtn = findViewById(R.id.plusOneBtn);
        plusTenBtn = findViewById(R.id.plusTenBtn);

        doneChall = findViewById(R.id.donechall);

        backBtn = findViewById(R.id.toolbar_back_post);
        challImg = findViewById(R.id.challImg);

        manager = (SensorManager) this.getSystemService(SENSOR_SERVICE);
        proximity = manager.getDefaultSensor(Sensor.TYPE_PROXIMITY);

        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");
        DatabaseReference valueRef = mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("Challenge");

        mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("Challenge").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                UserChallenge value = snapshot.getValue(UserChallenge.class);
                if (value != null) {
                    ChallengeFragment.proximityCount = value.getCurrentCount();
                    ChallengeFragment.progressDate = value.getProgressDate();
                    if(ChallengeFragment.proximityCount==100){
                        ChallengeFragment.proximityCount=0;
                    }
                    sitUpCountTV.setText(ChallengeFragment.proximityCount + " / 100");
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // 디비를 가져오던중 에러 발생 시
                Log.e("ChallengeFragment", String.valueOf(databaseError.toException())); // 에러문 출력
            }
        });

        if (ChallengeFragment.challType == 1) {
            challImg.setImageResource(R.drawable.situps);
        } else if (ChallengeFragment.challType == 2) {
            challImg.setImageResource(R.drawable.squats);
        } else if (ChallengeFragment.challType == 3) {
            challImg.setImageResource(R.drawable.pushups);
        }

        if (proximity != null) {
            proximityMaximumRange = proximity.getMaximumRange();
        }

        minusOneBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChallengeFragment.proximityCount -= 1;
                if (ChallengeFragment.proximityCount < 0) {
                    ChallengeFragment.proximityCount = 0;
                }
                sitUpCountTV.setText(ChallengeFragment.proximityCount + " / 100");
            }
        });
        minusTenBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChallengeFragment.proximityCount -= 10;
                if (ChallengeFragment.proximityCount < 0) {
                    ChallengeFragment.proximityCount = 0;
                }
                sitUpCountTV.setText(ChallengeFragment.proximityCount + " / 100");
            }
        });
        plusOneBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChallengeFragment.proximityCount += 1;
                if (ChallengeFragment.proximityCount > 100) {
                    ChallengeFragment.proximityCount = 100;
                }
                sitUpCountTV.setText(ChallengeFragment.proximityCount + " / 100");
            }
        });
        plusTenBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ChallengeFragment.proximityCount += 10;
                if (ChallengeFragment.proximityCount > 100) {
                    ChallengeFragment.proximityCount = 100;
                }
                sitUpCountTV.setText(ChallengeFragment.proximityCount + " / 100");
            }
        });
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        doneChall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                valueRef.child("currentCount").setValue(ChallengeFragment.proximityCount);
                if (ChallengeFragment.proximityCount == 100) {
                    valueRef.child("currentCount").setValue(0);
                    valueRef.child("progressDate").setValue(++ChallengeFragment.progressDate);
                }
                finish();
            }
        });

    }

    protected void onResume() {
        super.onResume();
        //액티비티가  동작되할 때만 센서가 동작해야 베터리를 아낄 수 있다.

        // 일반적으로 센서 등록은 액티비티의 onResume() 메서드에서 수행한다.
        manager.registerListener(listener, proximity, SensorManager.SENSOR_DELAY_UI);


    }

    protected void onPause() {
        super.onPause();

        manager.unregisterListener(listener);
        //액티비티가 동작 중일 때만 센서를 사용하기 위해 꺼지기 직전인 onPause()에서 메소드 센서 해제
    }

    SensorEventListener listener = new SensorEventListener() {
        @Override
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() == Sensor.TYPE_PROXIMITY) {
                float distance = sensorEvent.values[0];

                if (distance < proximityMaximumRange) {
                    if (!isNear) {
                        ChallengeFragment.proximityCount++;
                        if (ChallengeFragment.proximityCount > 100) {
                            ChallengeFragment.proximityCount = 100;
                        }


                        //sitUpConuntTV.setBackgroundColor(
                        //         ResourcesCompat.getColor(getResources(),
                        //                 android.R.color.holo_red_dark, null));
                        vibrator.vibrate(500);
                        sitUpCountTV.setText(ChallengeFragment.proximityCount + " / 100");
                    }
                    isNear = true;
                } else {
                    isNear = false;
                    //sitUpConuntTV.setText("멀어 졌습니다.count : " + proximityCount);
                }


            }
        }

        @Override
        public void onAccuracyChanged(Sensor sensor, int accuracy) {

        }
    };


}
