package com.example.healxercise;

import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapFragment;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.protobuf.StringValue;
import com.google.android.gms.maps.model.LatLng;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


public class MatchingDetail extends AppCompatActivity implements OnMapReadyCallback {
    Button joinBtn;

    String matchingId;
    String nickname;
    String nop;
    int nopi, nowPeople;
    TextView meetDetTitle, meetDetLocation, meetDetTime, workType, peopleList, peopleCount;
    MapFragment matching_map;
    String loca;
    String[] headCount;
    boolean isPass=false;

    private GoogleMap googleMap;


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.matching_detail);
        Intent intent1 = getIntent();

        matchingId = intent1.getStringExtra("matchingId");
        nickname = intent1.getStringExtra("nickname");
        nop = intent1.getStringExtra("nop");
        loca = intent1.getStringExtra("location");

        //nop="3";
        matching_map = (MapFragment) getFragmentManager().findFragmentById(R.id.meetMap);
        matching_map.getMapAsync(this);

        nopi = Integer.parseInt(nop);


        meetDetTitle = findViewById(R.id.meetDetTitle);
        meetDetLocation = findViewById(R.id.meetDetLocation);
        meetDetTime = findViewById(R.id.meetDetTime);
        workType = findViewById(R.id.workType);
        peopleCount = findViewById(R.id.peopleCount);
        peopleList = findViewById(R.id.peopleList);

        joinBtn = findViewById(R.id.meetJoin);


        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(nickname).child("Matching").child(matchingId);

        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                meetDetTitle.setText(snapshot.child("title").getValue(String.class));
                meetDetLocation.setText(snapshot.child("location").getValue(String.class));
                String time = snapshot.child("theDate").getValue(String.class) + " " + snapshot.child("theHour").getValue(String.class) + " : " + snapshot.child("theMinute").getValue(String.class);
                meetDetTime.setText(time);
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH : mm");
                Date curDate = new Date();
                String formatDate = dateFormat.format(curDate);
                Date matchTime=null;
                Date nowTime=null;
                try {
                    matchTime = dateFormat.parse(time);
                    nowTime = dateFormat.parse(formatDate);
                }catch (ParseException e){
                    e.printStackTrace();
                }
                int result = nowTime.compareTo(matchTime);

                if (result > 0)
                {
                    joinBtn.setText("돌아가기");
                    isPass =true;
                }


                workType.setText(snapshot.child("workType").getValue(String.class));

                ref.child("HeadCount").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        headCount = new String[(int) snapshot.getChildrenCount()];
                        int i = 0;
                        for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                            headCount[i] = userSnapshot.getKey();
                            if (HomeFragment.nickname.equals(headCount[i]) && isPass ==false) {
                                joinBtn.setText("참가취소");
                            }
                            i++;
                        }
                        nowPeople = i;

                        if (nickname.equals(HomeFragment.nickname) && isPass == false) {
                            joinBtn.setText("삭제하기");
                        }
                        peopleCount.setText("참가인원 " + String.valueOf(nowPeople) + "/" + String.valueOf(nopi));
                        String list = "";
                        for (int l = 0; l < headCount.length; l++) {
                            list += headCount[l] + "\n";
                        }
                        peopleList.setText(list);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });


            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




        DatabaseReference ref2 = ref;
        joinBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (joinBtn.getText().toString().equals("신청하기")) {
                    boolean check = false;
                    for (int k = 0; k < headCount.length; k++) {
                        if (headCount[k].equals(HomeFragment.nickname)) {
                            check = true;
                        }
                    }
                    if (check == true) {
                        Toast.makeText(MatchingDetail.this, "이미 참여중", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (nowPeople < nopi) {
                        ref2.child("HeadCount").child(HomeFragment.nickname).setValue(HomeFragment.nickname);
                        AlertDialog.Builder builder = new AlertDialog.Builder(MatchingDetail.this);
                        AlertDialog dialog = builder.setMessage("신청되었습니다!")
                                .setNegativeButton("확인", null).create();
                        dialog.show();
                        //Toast.makeText(MatchingDetail.this, "참여완 ^^7", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MatchingDetail.this, "참가 실패 : 참여인원이 초과되었습니다", Toast.LENGTH_SHORT).show();
                    }
                }else if(joinBtn.getText().toString().equals("참가취소")){
                    DatabaseReference match_cancle = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(nickname).child("Matching").child(matchingId).child("HeadCount").child(HomeFragment.nickname);
                    match_cancle.removeValue();
                    finish();
                }else if (joinBtn.getText().toString().equals("삭제하기"))
                {
                    DatabaseReference match_remove = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(nickname).child("Matching").child(matchingId);
                    match_remove.removeValue();
                    finish();
                }

            }
        });
    }


    @Override
    public void onMapReady(GoogleMap map) {
        googleMap = map;

        Context context = MatchingDetail.this;
        Location match_loction = addrToPoint(context);
        final LatLng matchLocation = new LatLng(match_loction.getLatitude(), match_loction.getLongitude());


        // 위치에 마커 추가
        // LatLng locationLatLng = new LatLng(latitude, longitude);
        MarkerOptions markerOptions = new MarkerOptions().position(matchLocation).title("모임 위치");
        Marker marker = googleMap.addMarker(markerOptions);

        // 카메라 이동 및 줌
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(matchLocation, 15));
    }

    public Location addrToPoint(Context context) {
        Location location = new Location("");
        Geocoder geocoder = new Geocoder(context);
        List<Address> addresses = null;

        try {
            addresses = geocoder.getFromLocationName(loca, 1);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (addresses != null) {
            for (int i = 0; i < addresses.size(); i++) {
                Address lating = addresses.get(i);
                location.setLatitude(lating.getLatitude());
                location.setLongitude(lating.getLongitude());
            }
        }
        return location;
    }

}
