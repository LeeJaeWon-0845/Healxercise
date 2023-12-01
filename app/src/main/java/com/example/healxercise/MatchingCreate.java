package com.example.healxercise;

import static com.example.healxercise.MatchingFragment.adapter;
import static com.example.healxercise.MatchingFragment.listView;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import org.checkerframework.checker.units.qual.C;

import java.util.Calendar;

public class MatchingCreate extends AppCompatActivity {
    private static final int REQUEST_ADDRESS = 1;

    TextView dateText,inputLoc;
    TextView title;
    TimePicker inputTime;
    Button create, cancel;
    EditText inputWork, inputTitle;
    Spinner inputNumber;
    RadioGroup level;
    RadioButton lvlVal;
    String theDate, theHour, theMinute;
    int hour=12, minute=00;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.matching_create);

        title = findViewById(R.id.toolbar_title);
        title.setText("매칭생성");

        final String[] matchingnumber = {"3","4","5","6","7","8","9","10"};

        create = findViewById(R.id.createMeetBtn);
        cancel = findViewById(R.id.cancelMeetBtn);
        inputLoc = findViewById(R.id.inputLocation);
        inputTime = findViewById(R.id.timepicker);
        dateText = findViewById(R.id.dateText);
        inputWork = findViewById(R.id.inputWorkout);
        inputTitle = findViewById(R.id.inputTitle);
        inputNumber = findViewById(R.id.inputNumber);
        level = findViewById(R.id.lvlButtonGroup);

        ArrayAdapter<String> s_adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, matchingnumber);
        inputNumber.setAdapter(s_adapter);

        inputLoc.setText("주소 입력");


        dateText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                calendar.add(Calendar.DATE, 7);
                long minDate = calendar.getTimeInMillis();

                DatePickerDialog datePickerDialog = new DatePickerDialog(MatchingCreate.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                                String selectedDate = year + "년 " + (month + 1) + "월 " + dayOfMonth + "일";
                                dateText.setText(selectedDate);
                                theDate = year+"-"+(month+1)+"-"+dayOfMonth;
                            }
                        },
                        Calendar.getInstance().get(Calendar.YEAR),
                        Calendar.getInstance().get(Calendar.MONTH),
                        Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
                );
                datePickerDialog.getDatePicker().setMinDate(minDate);
                datePickerDialog.show();
            }
        });

        inputTime.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener() {
            @Override
            public void onTimeChanged(TimePicker timePicker, int i, int i1) {
                hour = i;
                theHour = String.valueOf(hour);
                minute = i1;
                theMinute = String.valueOf(minute);
            }
        });

        create.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(theDate == null)
                {
                    Toast.makeText(MatchingCreate.this, "날짜를 입력해 주세요", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (theHour ==null || theMinute == null)
                {
                    Toast.makeText(MatchingCreate.this, "시간을 입력해주세요", Toast.LENGTH_SHORT).show();
                }
                if(inputWork.getText().toString().length() ==0)
                {
                    Toast.makeText(MatchingCreate.this, "운동 종류를 입력해주세요", Toast.LENGTH_SHORT).show();
                    return;
                }

                lvlVal = findViewById(level.getCheckedRadioButtonId());
                if(lvlVal==null)
                {
                    Toast.makeText(MatchingCreate.this, "난이도를 입력해주세요", Toast.LENGTH_SHORT).show();
                    return;
                }

                String peopleNum = inputNumber.getSelectedItem().toString();

                if(inputTitle.getText().toString().length() == 0)
                {
                    Toast.makeText(MatchingCreate.this, "제목을 입력해주세요", Toast.LENGTH_SHORT).show();
                    return;
                }
                if(inputLoc.getText().toString().equals("주소 입력"))
                {
                    Toast.makeText(MatchingCreate.this, "장소를 선택해주세요", Toast.LENGTH_SHORT).show();
                    return;
                }

                //필요한거 날짜, 시간, 종류, 난이도, 인원, 제목, 장소,만든놈닉네임


                Log.d("날짜는 : ",theDate);
                Log.d("시간은 : ",theHour+":"+theMinute);
                Log.d("종류는 : ",inputWork.getText().toString());
                Log.d("난이도는 : ",lvlVal.getText().toString());
                Log.d("인원은 : ",String.valueOf(peopleNum));
                Log.d("제목은 : ",inputTitle.getText().toString());
                Log.d("장소는 : ",inputLoc.getText().toString());
                Log.d("생성자 닉 : ",HomeFragment.nickname);



//                adapter.addItem(new MatchingListItem(inputTitle.getText().toString(), inputLoc.getText().toString(),
//                        dateText.getText().toString(), "18:00", inputNumber.getSelectedItem().toString(),
//                        inputWork.getText().toString(), lvlVal.getText().toString()));

                DatabaseReference ref1= FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(HomeFragment.nickname).child("Matching");

                String matchingId = ref1.push().getKey();

                MatchingListItem matchingListItem = new MatchingListItem(theDate, theHour, theMinute, inputWork.getText().toString(), lvlVal.getText().toString(), String.valueOf(peopleNum), inputTitle.getText().toString(),inputLoc.getText().toString(),HomeFragment.nickname, matchingId);
                ref1.child(matchingId).setValue(matchingListItem);

                ref1.child(matchingId).child("HeadCount").child(HomeFragment.nickname).setValue(HomeFragment.nickname);

                listView.setAdapter(adapter);
                finish();
            }
        });

        inputLoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (MatchingCreate.this,Googlemap_matching.class);
                startActivityForResult(intent, REQUEST_ADDRESS);
            }
        });

        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_ADDRESS) {
            if (resultCode == RESULT_OK) {
                String selectedAddress = data.getStringExtra("selected_address");

                inputLoc.setText(selectedAddress);
            }
        }
    }
}
