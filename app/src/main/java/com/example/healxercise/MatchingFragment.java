package com.example.healxercise;

import static android.content.Context.MODE_PRIVATE;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapFragment;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import org.checkerframework.checker.units.qual.C;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;

public class MatchingFragment extends Fragment implements OnMapReadyCallback {

    public void onAttach(Context context) {
        super.onAttach(context);
    }

    public void onResume() {
        super.onResume();


    }

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;
    int k = 0;
    int checknow = 0;
    static View view;

    public static MatchingListItemAdapter adapter;

    public static MypageFragment mypageFragment;
    private GoogleMap mMap;
    private static final int REFRESH_INTERVAL = 4000; // 새로고침 간격: 4초
    private Handler handler;
    private Runnable refreshRunnable;

    Button selectMatchButton, randomMatchButton; //매치 선택 버튼
    ConstraintLayout matchingView, randomMatchingView;
    FloatingActionButton meetCreate, currLoc; //매치 생성 버튼, 현재 위치 버튼
    HorizontalCalendar horizontalCalendar;
    String[][] matchArray;
    String syear, smonth, sday, str_date;
    //str_date =
    Calendar cal = Calendar.getInstance();
    int y, m, d;
    public static ListView listView; //매치 리스트
    public static MatchingFragment fragment;
    int year, month, day;
    String myNick;

    private FirebaseDatabase mFirebaseDB = FirebaseDatabase.getInstance(); //파이어베이스 DB
    private DatabaseReference mDatabaseRef = mFirebaseDB.getReference("Healxercise").child("Location");
    private StorageReference mStorageRef = FirebaseStorage.getInstance().getReference("Healxercise").child("Food");

    public MatchingFragment(MypageFragment mypageFragment) {
        // Required empty public constructor
        this.mypageFragment = mypageFragment;
    }

    public static MatchingFragment newInstance(String param1, String param2) {
        fragment = new MatchingFragment(mypageFragment);
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }

        //어댑터에 아이템 적용
        adapter = new MatchingListItemAdapter();
        y = cal.get(Calendar.YEAR);
        m = cal.get(Calendar.MONTH) + 1;
        d = cal.get(Calendar.DAY_OF_MONTH);
        str_date = String.valueOf(y) + "-" + String.valueOf(m) + "-" + String.valueOf(d);


        reMatch();

        DatabaseReference ref_1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount");

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            view = inflater.inflate(R.layout.fragment_matching, container, false);
            TextView title = view.findViewById(R.id.toolbar_title);
            title.setText("매칭");
        } catch (InflateException e) {
            // 구글맵 View가 이미 inflate되어 있는 상태이므로, 에러를 무시합니다.
        }
        myNick = HomeFragment.nickname.toString();
        ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, MODE_PRIVATE);
        MapFragment mapFragment = (MapFragment) getActivity().getFragmentManager().findFragmentById(R.id.randomMap);
        mapFragment.getMapAsync(this);

        //바인딩 선언
        meetCreate = view.findViewById(R.id.addButton);
        selectMatchButton = view.findViewById(R.id.selectMatchButton);
        randomMatchButton = view.findViewById(R.id.randomMatchButton);
        matchingView = view.findViewById(R.id.matchingView);
        randomMatchingView = view.findViewById(R.id.randomMatchingView);
        currLoc = view.findViewById(R.id.currLocButton);

        selectMatchButton.setOnClickListener(button -> {
            matchingView.setVisibility(View.VISIBLE);
            randomMatchingView.setVisibility(View.GONE);
        });

        randomMatchButton.setOnClickListener(view1 -> {
            matchingView.setVisibility(View.GONE);
            randomMatchingView.setVisibility(View.VISIBLE);
        });

        listView = view.findViewById(R.id.listview);
        listView.setAdapter(adapter);


        handler = new Handler(Looper.getMainLooper());
        refreshRunnable = new Runnable() {
            @Override
            public void run() {
                reMatch();
                Log.d("스레드", "");
                // 다시 5초 후에 실행
                handler.postDelayed(this, REFRESH_INTERVAL);
            }
        };
        handler.post(refreshRunnable);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            //아이템 클릭 시 발생하는 이벤트
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                //Intent intent1 = new Intent(getActivity(), MatchingDetail.class);
                Intent intent2 = new Intent(getActivity(), MatchingCreateDetail.class);
                ;

                if (adapter.getCount() > 1) {
                    startActivity(intent2);
                } else {
                    // startActivity(intent1);
                }
            }
        });

        Calendar startDate = Calendar.getInstance();
        startDate.add(Calendar.MONTH, -1);

        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.MONTH, 1);

        // Check if horizontalCalendar is already initialized
        if (horizontalCalendar != null) {
            horizontalCalendar.goToday(false);
        } else {
            // Create a new HorizontalCalendar
            horizontalCalendar = new HorizontalCalendar.Builder(view.getRootView(), R.id.matchCalView)
                    .range(startDate, endDate)
                    .datesNumberOnScreen(7)
                    .build();

            horizontalCalendar.setCalendarListener(new HorizontalCalendarListener() {
                @Override
                public void onDateSelected(Calendar date, int position) {
                    int year, month, day;

                    year = date.get(Calendar.YEAR);
                    month = date.get(Calendar.MONTH) + 1;
                    day = date.get(Calendar.DAY_OF_MONTH);

                    syear = String.valueOf(year);
                    smonth = String.valueOf(month);
                    sday = String.valueOf(day);

                    str_date = syear + "-" + smonth + "-" + sday;
                    reMatch();
                    Log.d("달력바뀌는", "");

                }
            });
        }

        meetCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), MatchingCreate.class);
                startActivity(intent);
            }
        });


        currLoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //TODO. 현재 위치를 추적하는 버튼
                mDatabaseRef.addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        //사용자 목록을 받아옴
                        Location myLoc = new Location("Service Provider");
                        Location oppoLoc = new Location("Service Provider");
                        String oppoName = "";
                        boolean myDataCheck = false, oppoDataCheck = false;

                        for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                            String name = userSnapshot.getKey().toString();
                            //내 데이터 검색
                            if (name.equals(myNick)) {
                                UserLocation mine = userSnapshot.getValue(UserLocation.class);
                                myLoc.setLatitude(mine.getLatitude());
                                myLoc.setLongitude(mine.getLongitude());
                                myDataCheck = true;
                            }
                            //다른 사용자 데이터 검색
                            else if (!name.equals(myNick)) {
                                //사용자의 위치를 받아오기
                                UserLocation value = userSnapshot.getValue(UserLocation.class);
                                oppoName = value.getName();
                                oppoLoc.setLatitude(value.getLatitude());
                                oppoLoc.setLongitude(value.getLongitude());
                                oppoDataCheck = true;
                            }
                            if (myDataCheck && oppoDataCheck && Math.abs(myLoc.getLatitude() - oppoLoc.getLatitude()) <= 0.1 && Math.abs(myLoc.getLongitude() - oppoLoc.getLongitude())<= 0.1) {
                                break;
                            } else {
                                continue;
                            }
                        }

                        //마커 띄우기
                        MarkerOptions myMarker = new MarkerOptions();
                        myMarker.position(new LatLng(myLoc.getLatitude(), myLoc.getLongitude()));
                        myMarker.title(myNick);
                        mMap.addMarker(myMarker);

                        MarkerOptions oppoMarker = new MarkerOptions();
                        Log.e("ee", String.valueOf(myMarker.getPosition()));
                        oppoMarker.position(new LatLng(oppoLoc.getLatitude(), oppoLoc.getLongitude()));
                        oppoMarker.title(oppoName);
                        Log.e("ww", String.valueOf(oppoMarker.getPosition()));
                        mMap.addMarker(oppoMarker);
                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng((myLoc.getLatitude() + oppoLoc.getLatitude()) / 2, (myLoc.getLongitude() + oppoLoc.getLongitude()) / 2), 14));
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.w("snapshot", error.toException());
                    }
                });
            }
        });
        return view;
    }

    public void reMatch() {
        DatabaseReference ref_1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount");
        ref_1.addListenerForSingleValueEvent(new ValueEventListener() { //
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Log.d("몇번옴", "");
                checknow = 0;
                k = 0;
                for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                    String matchNickname = userSnapshot.getKey();
                    DatabaseReference userMatchRef = ref_1.child(matchNickname).child("Matching");
                    matchArray = new String[100][10];
                    userMatchRef.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                                String matchId = postSnapshot.getKey();//매칭아이디 받아오기
                                DatabaseReference matchInfoRef = userMatchRef.child(matchId);
                                adapter = new MatchingListItemAdapter();
                                matchInfoRef.addValueEventListener(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot matchSnapshot) {
                                        if (matchSnapshot.exists()) {
                                            matchArray[k][0] = matchSnapshot.child("theDate").getValue(String.class);
                                            matchArray[k][1] = matchSnapshot.child("theHour").getValue(String.class);
                                            matchArray[k][2] = matchSnapshot.child("theMinute").getValue(String.class);
                                            matchArray[k][3] = matchSnapshot.child("workType").getValue(String.class);
                                            matchArray[k][4] = matchSnapshot.child("level").getValue(String.class);
                                            matchArray[k][5] = matchSnapshot.child("nop").getValue(String.class);
                                            matchArray[k][6] = matchSnapshot.child("title").getValue(String.class);
                                            matchArray[k][7] = matchSnapshot.child("location").getValue(String.class);
                                            matchArray[k][8] = matchSnapshot.child("nickname").getValue(String.class);
                                            matchArray[k][9] = matchSnapshot.child("matchingId").getValue(String.class);

                                            k++;
                                        }

                                        adapter = new MatchingListItemAdapter();
                                        for (int i = 0; i < k; i++) {
                                            if (matchArray[i][0].equals(str_date)) {
                                                adapter.addItem(new MatchingListItem(matchArray[i][0], matchArray[i][1], matchArray[i][2], matchArray[i][3], matchArray[i][4], matchArray[i][5], matchArray[i][6], matchArray[i][7], matchArray[i][8], matchArray[i][9]));
                                            }

                                        }
                                        listView.setAdapter(adapter);
                                        checknow = 1;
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
                }
                // postArray정렬필요==========================================================================================================
            }


            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }

        });
    }


    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        mMap.getUiSettings().setZoomControlsEnabled(true);
        FusedLocationProviderClient mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this.getContext());

        //현재위치 핸들링을 위한 동적 권한 수락 요청
        if (ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, MODE_PRIVATE);
        } else {
            mMap.setMyLocationEnabled(true);
            mMap.getUiSettings().setMyLocationButtonEnabled(true);
        }

        mFusedLocationClient.getLastLocation().addOnSuccessListener(this.getActivity(), new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                if (location == null) {
                    location.setLatitude(37.584);
                    location.setLongitude(126.925);
                } else {
                    //Double wayLatitude = location.getLatitude();
                    //Double wayLongitude = location.getLongitude();
                    Double wayLatitude = 37.584;
                    Double wayLongitude = 126.925;

                    //(37.584, 126.925);
                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 20));
                    saveLocation(myNick, wayLatitude, wayLongitude);
                }
            }
        });
    }

    public void saveLocation(String name, Double lat, Double lnt) {
        UserLocation userLocation = new UserLocation(name, lat, lnt);
        mDatabaseRef.child(name).setValue(userLocation);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (view != null) {
            ViewGroup parent = (ViewGroup) view.getParent();
            if (parent != null) {
                parent.removeView(view);
            }
        }
        handler.removeCallbacks(refreshRunnable);
    }

    private double haversine(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // 지구 반경 (단위: km)

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }
}

class UserLocation {
    String name;
    Double latitude;
    Double longitude;

    public UserLocation() {
    } //생성자 메소드

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public UserLocation(String name, Double latitude, Double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Map<String, Object> toMap() {
        HashMap<String, Object> result = new HashMap<>();
        result.put("name", name);
        result.put("latitude", latitude);
        result.put("longitude", longitude);

        return result;
    }
}
