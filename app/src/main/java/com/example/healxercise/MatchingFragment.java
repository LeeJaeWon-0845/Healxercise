package com.example.healxercise;

import static android.content.Context.MODE_PRIVATE;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.util.Log;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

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

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;

public class MatchingFragment extends Fragment implements OnMapReadyCallback{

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

    static View view;

    public static MatchingListItemAdapter adapter;

    public static MypageFragment mypageFragment;
    private GoogleMap mMap;

    Button selectMatchButton, randomMatchButton; //매치 선택 버튼
    ConstraintLayout matchingView, randomMatchingView;
    FloatingActionButton meetCreate, currLoc; //매치 생성 버튼, 현재 위치 버튼
    HorizontalCalendar horizontalCalendar;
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
          adapter =new MatchingListItemAdapter();

        adapter.addItem(new MatchingListItem("2023-12-8", "11","19","축구","상","3","키퍼, 오른쪽풀백 구함","대한민국 서울특별시 마포구 성산동515","3대500파운드","-Nk_37Xq6xHbD9oREGZQ"));
//        adapter.addItem(new MatchingListItem("같이 러닝할 사람", "서울틀별시 영등포구 양화동 1-43",
//                "2023/10/20", "18:00", "20", "러닝", "중"));
//        adapter.addItem(new MatchingListItem("축구 멤버 모집", "서울틀별시 영등포구 양화동 1-43",
//                "2023/10/25", "18:00", "20", "러닝", "하"));
//        adapter.addItem(new MatchingListItem("동작대교 10KM 러닝", "서울틀별시 영등포구 양화동 1-43",
//                "2023/10/25", "18:00", "20", "러닝", "상"));
//        adapter.addItem(new MatchingListItem("양화대교 5KM 러닝", "서울틀별시 영등포구 양화동 1-43",
//                "2023/10/25", "18:00", "20", "러닝", "하"));
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            view = inflater.inflate(R.layout.fragment_matching, container, false);
        }catch (InflateException e){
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
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            //아이템 클릭 시 발생하는 이벤트
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                //Intent intent1 = new Intent(getActivity(), MatchingDetail.class);
                Intent intent2 = new Intent(getActivity(), MatchingCreateDetail.class);;

                if(adapter.getCount() > 1) {
                    startActivity(intent2);
                } else {
                   // startActivity(intent1);
                }
            }
        });

        Calendar startDate = Calendar.getInstance();
        startDate.add(Calendar.MONTH,-1);

        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.MONTH,1);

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
                    year = date.get(Calendar.YEAR);
                    month = date.get(Calendar.MONTH) + 1;
                    day = date.get(Calendar.DAY_OF_MONTH);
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

                        for(DataSnapshot userSnapshot : snapshot.getChildren()) {
                            String name = userSnapshot.getKey().toString();
                            //내 데이터 검색
                            if(name.equals(myNick)) {
                                UserLocation mine = userSnapshot.getValue(UserLocation.class);
                                myLoc.setLatitude(mine.getLatitude());
                                myLoc.setLongitude(mine.getLongitude());
                                myDataCheck = true;
                            }
                            //다른 사용자 데이터 검색
                            else if(!name.equals(myNick)) {
                                //사용자의 위치를 받아오기
                                UserLocation value = userSnapshot.getValue(UserLocation.class);
                                oppoName = value.getName();
                                oppoLoc.setLatitude(value.getLatitude());
                                oppoLoc.setLongitude(value.getLongitude());
                                oppoDataCheck = true;
                            }
                            //내 데이터와 상대의 데이터가 모두 채워졌다면
                            if(myDataCheck && oppoDataCheck)
                                break;
                        }

                        //마커 띄우기
                        MarkerOptions myMarker = new MarkerOptions();
                        myMarker.position(new LatLng(myLoc.getLatitude(), myLoc.getLongitude()));
                        myMarker.title(myNick);
                        mMap.addMarker(myMarker);

                        MarkerOptions oppoMarker = new MarkerOptions();
                        Log.e("yyj", String.valueOf(oppoLoc.getLatitude()));
                        oppoMarker.position(new LatLng(oppoLoc.getLatitude(), oppoLoc.getLongitude()));
                        oppoMarker.title(oppoName);
                        Log.e("ww", String.valueOf(oppoMarker.getPosition()));
                        mMap.addMarker(oppoMarker);

                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(myLoc.getLatitude(), myLoc.getLongitude()), 15));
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

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        mMap.getUiSettings().setZoomControlsEnabled(true);
        FusedLocationProviderClient mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this.getContext());

        //현재위치 핸들링을 위한 동적 권한 수락 요청
        if(ActivityCompat.checkSelfPermission(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED){
            ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION},MODE_PRIVATE);
        } else {
            mMap.setMyLocationEnabled(true);
            mMap.getUiSettings().setMyLocationButtonEnabled(true);
        }

        mFusedLocationClient.getLastLocation().addOnSuccessListener(this.getActivity(), new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                if(location == null) {
                    location.setLatitude(37.584);
                    location.setLongitude(126.925);
                }
                else {
                    Double wayLatitude = location.getLatitude();
                    Double wayLongitude = location.getLongitude();

                    //(37.584, 126.925);
                    //(location.getLatitude(), location.getLongitude());
                    mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(location.getLatitude(), location.getLongitude()), 15));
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

    public UserLocation() {} //생성자 메소드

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
