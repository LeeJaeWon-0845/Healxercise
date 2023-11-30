package com.example.healxercise;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.Calendar;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;


public class foodrecode extends AppCompatActivity {

    TextView calendarTextView;
    int year, month, day;

    ImageView gallery1,gallery2,gallery3,gallery4;
    private FirebaseDatabase mFirebaseDB = FirebaseDatabase.getInstance(); //파이어베이스 DB
    private DatabaseReference mDatabaseRef = mFirebaseDB.getReference("Healxercise").child("Food");//실시간

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.foodrecord);

        gallery1 = findViewById(R.id.gallery1);
        gallery2 = findViewById(R.id.gallery2);
        gallery3 = findViewById(R.id.gallery3);
        gallery4 = findViewById(R.id.gallery4);

        gallery1.setImageResource(R.drawable.salad);
        gallery2.setImageResource(R.drawable.ic_outline_photo_camera_24);
        gallery3.setImageResource(R.drawable.ic_outline_photo_camera_24);
        gallery4.setImageResource(R.drawable.ic_outline_photo_camera_24);

//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        calendarTextView = findViewById(R.id.cal_textview);

        Calendar startDate = Calendar.getInstance();
        startDate.add(Calendar.MONTH,-1);

        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.MONTH,1);

        HorizontalCalendar horizontalCalendar = new HorizontalCalendar.Builder(this,R.id.calview)
                .range(startDate, endDate)
                .datesNumberOnScreen(7)
                .build();

        year = startDate.get(Calendar.YEAR);
        month = startDate.get(Calendar.MONTH)+2;
        day = startDate.get(Calendar.DAY_OF_MONTH);

        calendarTextView.setText(year + "년" + month +"월" + day +"일");

        horizontalCalendar.setCalendarListener(new HorizontalCalendarListener() {
            @Override
            public void onDateSelected(Calendar date, int position) {

                year = date.get(Calendar.YEAR);
                month = date.get(Calendar.MONTH)+1;
                day = date.get(Calendar.DAY_OF_MONTH);

                calendarTextView.setText(year + "년" + month +"월" + day +"일");
            }
        });

        gallery1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, 1);
            }
        });
        gallery2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, 2);
            }
        });
        gallery3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, 3);
            }
        });
        gallery4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, 4);
            }
        });
    }
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        switch(requestCode) {
            case 1:
                if (resultCode == RESULT_OK) {
                    Uri uri = data.getData();
                    gallery1.setImageURI(uri);
                }
                break;
            case 2:
                if (resultCode == RESULT_OK) {
                    Uri uri = data.getData();
                    gallery2.setImageURI(uri);
                }
                break;
            case 3:
                if (resultCode == RESULT_OK) {
                    Uri uri = data.getData();
                    gallery3.setImageURI(uri);
                }
                break;
            case 4:
                if (resultCode == RESULT_OK) {
                    Uri uri = data.getData();
                    gallery4.setImageURI(uri);
                }
                break;
        }
    }


}
