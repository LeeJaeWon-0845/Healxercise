package com.example.healxercise;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.dinuscxj.progressbar.CircleProgressBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;

public class ExerciseRecodeActivity extends AppCompatActivity {
    private ListView listView;
    private CustomAdapter adapter;
    private ArrayList<mydata> data;
    private ArrayList<Boolean> visible;

    int listCount = 0;

    TextView calendarTextView;

    //boolean visible = false;

    int year, month, day;
    static String fullDate;

    @Override
    protected void onResume() {
        super.onResume();
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exercise_recode);

        FloatingActionButton addBtn = findViewById(R.id.addbtn);
        listView = findViewById(R.id.list1);

//        data = new ArrayList<>();
//        data.add("Pull-up");
//        data.add("Lat Pulldown");
//
//        adapter = new CustomAdapter(this, R.layout.listview, data);
//        listView.setAdapter(adapter);

        data = new ArrayList<>();
        visible = new ArrayList<>();

        calendarTextView = findViewById(R.id.cal_textview);
        TextView titleTv = findViewById(R.id.toolbar_title);
//전역 선언하면 안됨??
        ImageButton exitButton = findViewById(R.id.toolbar_exit);
        titleTv.setText("운동기록");

        Calendar startDate = Calendar.getInstance();
        startDate.add(Calendar.MONTH, -1);

        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.MONTH, 1);

        HorizontalCalendar horizontalCalendar = new HorizontalCalendar.Builder(this, R.id.calview)
                .range(startDate, endDate)
                .datesNumberOnScreen(7)
                .build();

        year = startDate.get(Calendar.YEAR);
        month = startDate.get(Calendar.MONTH) + 2;
        day = startDate.get(Calendar.DAY_OF_MONTH);

        calendarTextView.setText(year + "년 " + month + "월 " + day + "일");

        horizontalCalendar.setCalendarListener(new HorizontalCalendarListener() {
            @Override
            public void onDateSelected(Calendar date, int position) {
                SimpleDateFormat theDate = new SimpleDateFormat("yyyy-MM-dd");
                String exerDate = theDate.format(date.getTime());

                fullDate = exerDate;
                year = date.get(Calendar.YEAR);
                month = date.get(Calendar.MONTH) + 1;
                day = date.get(Calendar.DAY_OF_MONTH);

                calendarTextView.setText(year + "년 " + month + "월 " + day + "일 ");
                data.clear();
                //data.add(new mydata("bi", "hi"));

                DatabaseReference db = FirebaseDatabase.getInstance().getReference("Healxercise")
                        .child("UserAccount")
                        .child(HomeFragment.nickname)
                        .child("UserExercise")
                        .child(fullDate);

                db.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        for (DataSnapshot exerSnapshot : snapshot.getChildren()) {
                            String exerId = exerSnapshot.getKey();

                            // 특정 날짜의 모든 데이터를 가져오는 경로로 변경
                            DatabaseReference db2 = db.child(exerId);
                            db2.addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {
                                    if (snapshot.exists()) {
                                        String exerciseName = snapshot.child("name").getValue(String.class);
                                        String detail = snapshot.child("detail").getValue(String.class);

                                        if (exerciseName != null && detail != null) {
                                            data.add(new mydata(exerciseName, detail));
                                            visible.add(false);
                                            //listCount++;
                                            runOnUiThread(new Runnable() {
                                                @Override
                                                public void run() {
                                                    // 어댑터 조작 코드
                                                    adapter.notifyDataSetChanged();
                                                }
                                            });
                                        }
                                    }
                                }

                                @Override
                                public void onCancelled(@NonNull DatabaseError error) {
                                    // 취소 처리
                                }
                            });
                        }

                        // 어댑터 초기화 및 설정은 for 루프가 끝난 후에 한 번만 수행
                        adapter = new CustomAdapter(ExerciseRecodeActivity.this, R.layout.exer_listview, data);
                        listView.setAdapter(adapter);
                        //setListViewHeightBasedOnChildren(listView);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        // 취소 처리
                    }
                });
            }
        });

        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), Dialog_Add_Exercise.class);
                startActivity(intent);
            }
        });
        exitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // 포지션 및 id는 리스트뷰 순서를 나타냄 0부터

                // 선택된 항목의 View 가져오기
                View selectedView = listView.getChildAt(position);

                if (selectedView != null) {
                    // 선택된 항목의 TextView 가져오기 (예시: nameTxt를 비활성화)
                    TextView nameTxt = selectedView.findViewById(R.id.detailTxt);
                    if (!visible.get(position)) {
                        nameTxt.setVisibility(View.VISIBLE);
                        nameTxt.setFocusable(false);
                        nameTxt.setTextColor(getResources().getColor(android.R.color.darker_gray));
                        visible.set(position,true);
                    }else{
                        nameTxt.setVisibility(View.GONE);
                        nameTxt.setFocusable(true);
                        nameTxt.setTextColor(getResources().getColor(android.R.color.darker_gray));
                        visible.set(position,false);
                    }
                    // TextView를 비활성화


                    // 추가로 다른 TextView 비활성화 또는 원하는 처리를 할 수 있습니다.
                }
            }
        });

    }

    public class CustomAdapter extends ArrayAdapter<mydata> {
        private Context context;
        private int layoutResourceId;
        private ArrayList<mydata> data;

        public CustomAdapter(Context context, int layoutResourceId, ArrayList<mydata> data) {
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
                holder.nameTxt = row.findViewById(R.id.nameTxt);
                holder.detaulTxt = row.findViewById(R.id.detailTxt);

                row.setTag(holder);
            } else {
                holder = (CustomAdapter.ViewHolder) row.getTag();
            }

            mydata item = data.get(position);
            holder.nameTxt.setText(item.getName());
            holder.detaulTxt.setText(item.getDetail());

            return row;
        }

        class ViewHolder {
            TextView nameTxt, detaulTxt;

        }
    }

    public static void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter == null) {
            //pre - conditionreturn;
        }
        int totalHeight = 0;
        int desiredWidth = View.MeasureSpec.makeMeasureSpec(listView.getWidth(),
                View.MeasureSpec.AT_MOST);
        for (int i = 0; i < listAdapter.getCount(); i++) {
            View listItem = listAdapter.getView(i, null, listView);
            listItem.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);
            totalHeight += listItem.getMeasuredHeight();
        }
        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight + (listView.getDividerHeight() *
                (listAdapter.getCount() - 1));
        listView.setLayoutParams(params);
        listView.requestLayout();
    }

    public class mydata {
        private String name;
        private String detail;

        public mydata(String name, String detail) {
            this.name = name;
            this.detail = detail;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }
    }
}