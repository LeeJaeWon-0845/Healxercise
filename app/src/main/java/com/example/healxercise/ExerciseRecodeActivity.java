package com.example.healxercise;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;

public class ExerciseRecodeActivity extends AppCompatActivity {
    private Button timer;
    private ListView listView;
    private CustomAdapter adapter;
    private ArrayList<String> data;

    TextView calendarTextView;
    int year, month, day;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exercise_recode);

        TextView addbtn = findViewById(R.id.addbtn);
        timer = findViewById(R.id.timer);
        Button exercise_done = findViewById(R.id.exercise_done);

        listView = findViewById(R.id.list1);
        data = new ArrayList<>();
        data.add("Pull-up");
        data.add("Lat Pulldown");

        adapter = new CustomAdapter(this, R.layout.listview, data);
        listView.setAdapter(adapter);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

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

        addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (ExerciseRecodeActivity.this,add_exercise.class);
                startActivity(intent);
            }
        });

        timer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog timerDialog = new timerset(ExerciseRecodeActivity.this);
                timerDialog.show();
            }
        });
        exercise_done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(ExerciseRecodeActivity.this);
                dlg.setTitle("운동 등록");
                dlg.setMessage("운동을 등록하시겠습니까?");
                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                });
                dlg.setNegativeButton("취소",null);
                dlg.show();
            }
        });
    }
    public class CustomAdapter extends ArrayAdapter<String> {
        private Context context;
        private int layoutResourceId;
        private ArrayList<String> data;

        public CustomAdapter(Context context, int layoutResourceId, ArrayList<String> data) {
            super(context, layoutResourceId, data);
            this.context = context;
            this.layoutResourceId = layoutResourceId;
            this.data = data;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View row = convertView;
            ViewHolder holder;

            if (row == null) {
                LayoutInflater inflater = ((Activity) context).getLayoutInflater();
                row = inflater.inflate(layoutResourceId, parent, false);

                holder = new ViewHolder();
                holder.textView = row.findViewById(R.id.name);

                row.setTag(holder);
            } else {
                holder = (ViewHolder) row.getTag();
            }

            String item = data.get(position);
            holder.textView.setText(item);

            return row;
        }

        class ViewHolder {
            TextView textView;
        }
    }
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home :
                finish();
        }
        return super.onOptionsItemSelected(item);
    }
}