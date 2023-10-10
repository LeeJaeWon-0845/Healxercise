package com.example.healxercise;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.dinuscxj.progressbar.CircleProgressBar;

import java.util.ArrayList;

import okhttp3.Challenge;

public class Challenging extends AppCompatActivity implements CircleProgressBar.ProgressFormatter{
    ListView listView;
    CustomAdapter adapter;
    ArrayList<String> data;

    private static final String DEFAULT_PATTERN = "%d%%";

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.challenging);

//        getSupportActionBar().setDisplayHomeAsUpEnabled(true); //툴바 뒤로가기

        listView = findViewById(R.id.chall_list);
        data = new ArrayList<>();
        data.add("1일차");
        data.add("2일차");
        data.add("3일차");
        data.add("4일차");
        data.add("5일차");
        data.add("6일차");
        data.add("7일차");

        adapter = new CustomAdapter(this, R.layout.chal_listview, data);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent (Challenging.this,Sensorchall.class);
                startActivity(intent);
            }
        });
    }

    @Override
    public CharSequence format(int progress, int max) {
        return String.format(DEFAULT_PATTERN, (int) ((float) progress / (float) max * 100));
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
            CustomAdapter.ViewHolder holder;

            if (row == null) {
                LayoutInflater inflater = ((Activity) context).getLayoutInflater();
                row = inflater.inflate(layoutResourceId, parent, false);

                holder = new CustomAdapter.ViewHolder();
                holder.textView = row.findViewById(R.id.day);
                holder.circleProgressBar = row.findViewById(R.id.circlebar);

                row.setTag(holder);
            } else {
                holder = (CustomAdapter.ViewHolder) row.getTag();
            }

            String item = data.get(position);
            holder.textView.setText(item);
            holder.circleProgressBar.setProgress(70);

            return row;
        }

        class ViewHolder {
            TextView textView;
            CircleProgressBar circleProgressBar;
        }
    }
//    public boolean onOptionsItemSelected(MenuItem item) {
//        switch (item.getItemId()) {
//            case android.R.id.home :
//                finish();
//        }
//        return super.onOptionsItemSelected(item);
//    }
}
