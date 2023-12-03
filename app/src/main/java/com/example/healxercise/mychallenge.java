package com.example.healxercise;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class mychallenge extends AppCompatActivity {

    private CustomAdapter adapter;
    private ArrayList<mydata> data;
    ListView mychallList;

    @Override
    protected void onResume() {
        super.onResume();

        data.clear();
        readDataList();
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mychallenge);

        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);
        mychallList = findViewById(R.id.listMyChall);

        title.setText("내 성공 챌린지 목록");

        data = new ArrayList<>();


        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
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
                holder.dateTxt = row.findViewById(R.id.dateTxt);
                holder.completeDate = row.findViewById(R.id.completeDateTxt);
                holder.imgChall = row.findViewById(R.id.imgChall);

                row.setTag(holder);
            } else {
                holder = (CustomAdapter.ViewHolder) row.getTag();
            }

            mydata item = data.get(position);


            holder.dateTxt.setText("도전 " + item.getTotalDate().toString() + "일");
            holder.completeDate.setText(item.getCompleteDate());

            if (item.getName() == 1) {
                holder.imgChall.setImageResource(R.drawable.situps);
                holder.nameTxt.setText("Sit-Up");
            } else if (item.getName() == 2) {
                holder.imgChall.setImageResource(R.drawable.squats);
                holder.nameTxt.setText("Squat");
            } else if (item.getName() == 3) {
                holder.imgChall.setImageResource(R.drawable.pushups);
                holder.nameTxt.setText("Push-Up");
            }


            return row;
        }

        class ViewHolder {
            TextView nameTxt, dateTxt, completeDate;
            ImageView imgChall;

        }
    }

    public class mydata {
        private int challName;
        private Long challDate;
        private String completeDate;

        public mydata(int name, Long totalDate, String completeDate) {
            this.challName = name;
            this.challDate = totalDate;
            this.completeDate = completeDate;
        }

        public int getName() {
            return challName;
        }

        public void setName(int name) {
            this.challName = name;
        }

        public Long getTotalDate() {
            return challDate;
        }

        public void setTotalDate(Long totalDate) {
            this.challDate = totalDate;
        }

        public String getCompleteDate() {
            return completeDate;
        }

        public void setCompleteDate(String completeDate) {
            this.completeDate = completeDate;
        }
    }

    public void readDataList() {
        DatabaseReference db = FirebaseDatabase.getInstance().getReference("Healxercise")
                .child("UserAccount")
                .child(HomeFragment.nickname)
                .child("CompleteChallenge");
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
                                Integer exerciseName = snapshot.child("challType").getValue(Integer.class);
                                String completeDate = snapshot.child("completeDate").getValue(String.class).trim();
                                Long totalDate = snapshot.child("totalDate").getValue(Long.class);


                                if (exerciseName != null && completeDate != null && totalDate != null) {
                                    data.add(new mydata(exerciseName, totalDate, completeDate));
                                    //sucess_chall_count++;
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
                adapter = new CustomAdapter(mychallenge.this, R.layout.mychall_listview, data);
                mychallList.setAdapter(adapter);
                //setListViewHeightBasedOnChildren(listView);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // 취소 처리
            }
        });
    }
}
