package com.example.healxercise;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class mymatching extends AppCompatActivity {
    private ListView matchinglist;
    private MymatchinglistAapater mtadapter;

    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.mymatching);

        final String[] matchigtime = {"참여했던 운동 매칭", "참여할 운동 매칭"};

        Spinner spinner = (Spinner) findViewById(R.id.spinner1);
        matchinglist = (ListView) findViewById(R.id.matchinglist);

        ArrayAdapter<String> s_adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_dropdown_item, matchigtime);
        spinner.setAdapter(s_adapter);

        ArrayList<String> dataList = new ArrayList<>();

        mtadapter = new MymatchinglistAapater(dataList);
        matchinglist.setAdapter(mtadapter);

        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);

        title.setText("내 매칭 목록");

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();

                dataList.clear();

                if (selectedItem.equals("참여했던 운동 매칭")) {
                    dataList.add("같이 러닝할 사람, 2023.05.22, 중,마감");
                    dataList.add("테니스 쳐요, 2023.05.24, 상,마감");
                } else {
                    dataList.add("배드민턴 사람, 2023.06.30, 하,진행중");
                }
                mtadapter.notifyDataSetChanged();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                dataList.clear();

                dataList.add("같이 러닝할 사람, 2023.05.22, 중,마감");
                dataList.add("테니스 쳐요, 2023.05.24, 상,마감");

                mtadapter.notifyDataSetChanged();
            }
        });
    }

    private class MymatchinglistAapater extends BaseAdapter {
        private ArrayList<String> dataList;

        public MymatchinglistAapater(ArrayList<String> dataList) {
            this.dataList = dataList;
        }

        @Override
        public int getCount() {
            return dataList.size();
        }

        @Override
        public Object getItem(int position) {
            return dataList.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                convertView = inflater.inflate(R.layout.matchinglistview_item, parent, false);
            }
            String item = dataList.get(position);
            String[] items = item.split(",");

            TextView pointdetails = convertView.findViewById(R.id.meetTitle);
            TextView pointnum = convertView.findViewById(R.id.meetDate);
            TextView pointdate = convertView.findViewById(R.id.meetLvl);
            TextView pointplus = convertView.findViewById(R.id.meetSchedule);

            pointdetails.setText(items[0]);
            pointnum.setText(items[1]);
            pointdate.setText(items[2]);
            pointplus.setText(items[3]);

            return convertView;

        }
    }
}

