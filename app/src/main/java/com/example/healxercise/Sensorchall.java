package com.example.healxercise;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.os.Vibrator;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

public class Sensorchall extends AppCompatActivity {
    TextView sitUpConuntTV;
    private int proximityCount = 0;
    private Vibrator vibrator;
    float proximityMaximumRange;

    private boolean isNear = false;

    SensorManager manager;
    Sensor proximity;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sensor_chall);

        vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);

        sitUpConuntTV = findViewById(R.id.sitUpCount);

        manager = (SensorManager) this.getSystemService(SENSOR_SERVICE);
        proximity = manager.getDefaultSensor(Sensor.TYPE_PROXIMITY);

        if (proximity != null) {
            proximityMaximumRange = proximity.getMaximumRange();

        }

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
                        proximityCount++;

                        //sitUpConuntTV.setBackgroundColor(
                       //         ResourcesCompat.getColor(getResources(),
                       //                 android.R.color.holo_red_dark, null));
                        vibrator.vibrate(500);
                        sitUpConuntTV.setText(proximityCount + " / 100");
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
