package com.example.healxercise;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    private LineChart lineChart;
    private LinearLayout ClickedLayout;

    private DatabaseReference databaseReference;

    TextView nickTxtView;

    public static String nickname="";   // ""로 초기화 안하면 null child 에러남
    public String email;
    //public static String uid;

    public void onAttach(Context context) {
        super.onAttach(context);
    }

    public void onResume() {
        super.onResume();
    }

//    ViewPager2 viewPager2;
//    ItemAdapter itemAdapter;
//    int[] images = {R.drawable.viewpager_event, R.drawable.viewpager_event, R.drawable.viewpager_event, R.drawable.viewpager_event};

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        LinearLayout weigthCircle = (LinearLayout) view.findViewById(R.id.weight_circle);
        LinearLayout muscleCircle = (LinearLayout) view.findViewById(R.id.muscle_circle);
        LinearLayout fatCircle = (LinearLayout) view.findViewById(R.id.fat_circle);
        LinearLayout foodbtn = view.findViewById(R.id.foodbtn);
        LinearLayout exercisebtn = view.findViewById(R.id.exercisebtn);
        nickTxtView = view.findViewById(R.id.toolbar_nickname);

//        viewPager2 = view.findViewById(R.id.viewPager2);
//        itemAdapter = new ItemAdapter(images);
//
//        viewPager2.setAdapter(itemAdapter);

        //TODO. 고치기
        //TextView nicktoolbar = getActivity().findViewById(R.id.toolbar_title);

        FirebaseAuth mAuth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = mAuth.getCurrentUser();

        String uid = currentUser.getUid();

        if (currentUser != null) {
            email = currentUser.getEmail();
            DatabaseReference databaseReference1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount");

            databaseReference1.addListenerForSingleValueEvent(new ValueEventListener() { //UserAccount를 가져옴
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                        //UserAccount의 자식들인 닉네임을 하나씩 검사 각 닉네임은userSnapshot에 담긴다
                        String nickname1 = userSnapshot.getKey();   //닉네임을 가져온다

                        //해당 닉네임의 유저 정보를 가져온다
                        DatabaseReference emailRef = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(nickname1);
                        emailRef.addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                String unknownEmail = snapshot.child("email").getValue(String.class);
                                if (email.equals(unknownEmail)) {
                                    nickname = snapshot.child("nickname").getValue(String.class);
                                    nickTxtView.setText(nickname + " 님");
                                    //uid = snapshot.child("idToken").getValue(String.class);
                                    loadChallData();
                                    Log.d("test", "현재 회원의 nickname은" + nickname + "이고 uid는" + uid);
                                    //Toast.makeText(getContext(), "현재 회원의 nickname은"+nickname+"이고 uid는" + uid, Toast.LENGTH_SHORT).show();
                                }

                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
//            uid = currentUser.getUid();
//
//
//            DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(uid);
//
//            databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
//                @Override
//                public void onDataChange(@NonNull DataSnapshot snapshot) {
//                    UserAccount value = snapshot.getValue(UserAccount.class);
//                    if (value != null) {
//
//                        String email = value.getEmail();
//                        String password = value.getPassword();
//                        nickname = value.getNickname();
//
//                        //TODO. 고치기
//                        //nicktoolbar.setText(email);
////                        Log.e("HomeFragment", "불러온 닉네임 " + nickname);
////
////                        Log.e("HomeFragment", "Email: " + email);
//                        nickTxtView.setText(nickname+" 님");
//                    } else {
//                        Log.e("HomeFragment", "Data snapshot does not exist for UID: " + uid);
//                    }
//                }
//
//                @Override
//                public void onCancelled(@NonNull DatabaseError error) {
//                    Log.e("HomeFragment", "Error getting data", error.toException());
//                }
//            });
        } else {
            Log.e("HomeFragment", "Current user is null");
        }

        loadChallData();

        lineChart = (LineChart) view.findViewById(R.id.chart);

        MyMarkerView marker = new MyMarkerView(view.getContext(), R.layout.markerviewtext);
        marker.setChartView(lineChart);
        lineChart.setMarker(marker);

        List<Entry> weight = new ArrayList<>();


        weight.add(new Entry(1, 81.4f));
        weight.add(new Entry(2, 79.4f));
        weight.add(new Entry(3, 77.5f));
        weight.add(new Entry(4, 77.3f));
        weight.add(new Entry(5, 76.7f));
        weight.add(new Entry(6, 76.7f));
        //값

        LineDataSet lineDataSet = new LineDataSet(weight, "체중");
        lineDataSet.setLineWidth(3);
        lineDataSet.setCircleRadius(6);
        lineDataSet.setCircleColor(Color.parseColor("#FFA1B4DC"));
        lineDataSet.setCircleColorHole(Color.BLUE);
        lineDataSet.setColor(Color.parseColor("#FFA1B4DC"));
        lineDataSet.setDrawCircleHole(true);
        lineDataSet.setDrawCircles(true);
        lineDataSet.setDrawHorizontalHighlightIndicator(false);
        lineDataSet.setDrawHighlightIndicators(false);
        lineDataSet.setDrawValues(false);

        LineData lineData = new LineData(lineDataSet);
        lineChart.setData(lineData);

        XAxis xAxis = lineChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextColor(Color.BLACK);
        xAxis.mAxisRange = 6F;
        xAxis.enableGridDashedLine(8, 24, 0);
        xAxis.setGranularityEnabled(true);
        xAxis.setGranularity(1F);

        YAxis yLAxis = lineChart.getAxisLeft();
        yLAxis.setTextColor(Color.BLACK);

        YAxis yRAxis = lineChart.getAxisRight();
        yRAxis.setDrawLabels(false);
        yRAxis.setDrawAxisLine(false);
        yRAxis.setDrawGridLines(false);

        Description description = new Description();
        description.setText("");

        lineChart.setDoubleTapToZoomEnabled(false);
        lineChart.setDrawGridBackground(false);
        lineChart.setDescription(description);
        lineChart.animateY(2000, Easing.EasingOption.EaseInCubic);
        lineChart.invalidate();

        ClickedLayout = weigthCircle;
        weigthCircle.setBackgroundResource(R.drawable.chart_btn);

        weigthCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(weigthCircle);

                List<Entry> weight = new ArrayList<>();


                weight.add(new Entry(1, 81.4f));
                weight.add(new Entry(2, 79.4f));
                weight.add(new Entry(3, 77.5f));
                weight.add(new Entry(4, 77.3f));
                weight.add(new Entry(5, 76.7f));
                weight.add(new Entry(6, 76.7f));
                //값

                LineDataSet lineDataSet = new LineDataSet(weight, "체중");
                lineDataSet.setLineWidth(3);
                lineDataSet.setCircleRadius(6);
                lineDataSet.setCircleColor(Color.parseColor("#FFA1B4DC"));
                lineDataSet.setCircleColorHole(Color.BLUE);
                lineDataSet.setColor(Color.parseColor("#FFA1B4DC"));
                lineDataSet.setDrawCircleHole(true);
                lineDataSet.setDrawCircles(true);
                lineDataSet.setDrawHorizontalHighlightIndicator(false);
                lineDataSet.setDrawHighlightIndicators(false);
                lineDataSet.setDrawValues(false);

                LineData lineData = new LineData(lineDataSet);
                lineChart.setData(lineData);

                XAxis xAxis = lineChart.getXAxis();
                xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
                xAxis.setTextColor(Color.BLACK);
                xAxis.mAxisRange = 6F;
                xAxis.enableGridDashedLine(8, 24, 0);
                xAxis.setGranularityEnabled(true);
                xAxis.setGranularity(1F);

                YAxis yLAxis = lineChart.getAxisLeft();
                yLAxis.setTextColor(Color.BLACK);

                YAxis yRAxis = lineChart.getAxisRight();
                yRAxis.setDrawLabels(false);
                yRAxis.setDrawAxisLine(false);
                yRAxis.setDrawGridLines(false);

                Description description = new Description();
                description.setText("");

                lineChart.setDoubleTapToZoomEnabled(false);
                lineChart.setDrawGridBackground(false);
                lineChart.setDescription(description);
                lineChart.animateY(2000, Easing.EasingOption.EaseInCubic);
                lineChart.invalidate();
            }
        });
        muscleCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(muscleCircle);

                List<Entry> muscle = new ArrayList<>();
                muscle.add(new Entry(1, 28.4f));
                muscle.add(new Entry(2, 29.4f));
                muscle.add(new Entry(3, 32.5f));
                muscle.add(new Entry(4, 35.3f));
                muscle.add(new Entry(5, 38.7f));
                muscle.add(new Entry(6, 40.4f));

                LineDataSet lineDataSet = new LineDataSet(muscle, "골격근량");
                lineDataSet.setLineWidth(3);
                lineDataSet.setCircleRadius(6);
                lineDataSet.setCircleColor(Color.parseColor("#FFA1B4DC"));
                lineDataSet.setCircleColorHole(Color.BLUE);
                lineDataSet.setColor(Color.parseColor("#FFA1B4DC"));
                lineDataSet.setDrawCircleHole(true);
                lineDataSet.setDrawCircles(true);
                lineDataSet.setDrawHorizontalHighlightIndicator(false);
                lineDataSet.setDrawHighlightIndicators(false);
                lineDataSet.setDrawValues(false);

                LineData lineData = new LineData(lineDataSet);
                lineChart.setData(lineData);

                XAxis xAxis = lineChart.getXAxis();
                xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
                xAxis.setTextColor(Color.BLACK);
                xAxis.mAxisRange = 6F;
                xAxis.enableGridDashedLine(8, 24, 0);
                xAxis.setGranularityEnabled(true);
                xAxis.setGranularity(1F);

                YAxis yLAxis = lineChart.getAxisLeft();
                yLAxis.setTextColor(Color.BLACK);

                YAxis yRAxis = lineChart.getAxisRight();
                yRAxis.setDrawLabels(false);
                yRAxis.setDrawAxisLine(false);
                yRAxis.setDrawGridLines(false);

                Description description = new Description();
                description.setText("");

                lineChart.setDoubleTapToZoomEnabled(false);
                lineChart.setDrawGridBackground(false);
                lineChart.setDescription(description);
                lineChart.animateY(2000, Easing.EasingOption.EaseInCubic);
                lineChart.invalidate();
            }
        });
        fatCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(fatCircle);

                List<Entry> fat = new ArrayList<>();
                fat.add(new Entry(1, 22.4f));
                fat.add(new Entry(2, 21.4f));
                fat.add(new Entry(3, 18.9f));
                fat.add(new Entry(4, 17.4f));
                fat.add(new Entry(5, 14.3f));
                fat.add(new Entry(6, 12.4f));

                LineDataSet lineDataSet = new LineDataSet(fat, "체지방률");
                lineDataSet.setLineWidth(3);
                lineDataSet.setCircleRadius(6);
                lineDataSet.setCircleColor(Color.parseColor("#FFA1B4DC"));
                lineDataSet.setCircleColorHole(Color.BLUE);
                lineDataSet.setColor(Color.parseColor("#FFA1B4DC"));
                lineDataSet.setDrawCircleHole(true);
                lineDataSet.setDrawCircles(true);
                lineDataSet.setDrawHorizontalHighlightIndicator(false);
                lineDataSet.setDrawHighlightIndicators(false);
                lineDataSet.setDrawValues(false);

                LineData lineData = new LineData(lineDataSet);
                lineChart.setData(lineData);

                XAxis xAxis = lineChart.getXAxis();
                xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
                xAxis.setTextColor(Color.BLACK);
                xAxis.mAxisRange = 6F;
                xAxis.enableGridDashedLine(8, 24, 0);
                xAxis.setGranularityEnabled(true);
                xAxis.setGranularity(1F);

                YAxis yLAxis = lineChart.getAxisLeft();
                yLAxis.setTextColor(Color.BLACK);

                YAxis yRAxis = lineChart.getAxisRight();
                yRAxis.setDrawLabels(false);
                yRAxis.setDrawAxisLine(false);
                yRAxis.setDrawGridLines(false);

                Description description = new Description();
                description.setText("");

                lineChart.setDoubleTapToZoomEnabled(false);
                lineChart.setDrawGridBackground(false);
                lineChart.setDescription(description);
                lineChart.animateY(2000, Easing.EasingOption.EaseInCubic);
                lineChart.invalidate();
            }
        });
        foodbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), foodrecode.class);
                startActivity(intent);
            }
        });

        exercisebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), ExerciseRecodeActivity.class);
                startActivity(intent);
            }
        });
        return view;
    }

    public void changeBackground(LinearLayout clickedLayout) {
        if (ClickedLayout != null) {
            ClickedLayout.setBackgroundResource(R.drawable.chart_btn2);
        }
        clickedLayout.setBackgroundResource(R.drawable.chart_btn);

        ClickedLayout = clickedLayout;
    }

    public void loadChallData() {
        DatabaseReference mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");
        mDatabaseRef.child("UserAccount").child(nickname).child("Challenge").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                UserChallenge value = snapshot.getValue(UserChallenge.class);
                if (value != null) {
                    ChallengeFragment.challType = value.getChallType();
                    ChallengeFragment.challDate = value.getTotalDate();
                    ChallengeFragment.proximityCount = value.getCurrentCount();
                    ChallengeFragment.progressDate = value.getProgressDate();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // 디비를 가져오던중 에러 발생 시
                Log.e("ChallengeFragment", String.valueOf(databaseError.toException())); // 에러문 출력
            }
        });
    }
}