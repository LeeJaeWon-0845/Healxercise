package com.example.healxercise;

import static com.example.healxercise.Recode.selectday;
import static com.example.healxercise.Recode.selectmonth;
import static com.example.healxercise.Recode.selectyear;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class exercise_recode extends AppCompatActivity {
    private Button timer;
    private ListView listView;
    private CustomAdapter adapter;
    private ArrayList<String> data;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exercise_recode);

        TextView todaydate = (TextView) findViewById(R.id.today);
        TextView addbtn = findViewById(R.id.addbtn);
        timer = (Button) findViewById(R.id.timer);
        Button exercise_done = (Button) findViewById(R.id.exercise_done);

        todaydate.setText(Integer.toString(selectyear) + "." + Integer.toString(selectmonth) + "." + Integer.toString(selectday));

        listView = findViewById(R.id.list1);
        data = new ArrayList<>();
        data.add("Pull-up");
        data.add("Lat Pulldown");

        adapter = new CustomAdapter(this, R.layout.listview, data);
        listView.setAdapter(adapter);

        addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (exercise_recode.this,add_exercise.class);
                startActivity(intent);
            }
        });

        timer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Dialog timerDialog = new timerset(exercise_recode.this);
                timerDialog.show();
            }
        });
        exercise_done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(exercise_recode.this);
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
}