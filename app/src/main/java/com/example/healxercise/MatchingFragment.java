package com.example.healxercise;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.Calendar;

import devs.mulham.horizontalcalendar.HorizontalCalendar;
import devs.mulham.horizontalcalendar.utils.HorizontalCalendarListener;

public class MatchingFragment extends Fragment {

    private AppCompatActivity mat;

    public void onAttach(Context context) {
        super.onAttach(context);
        mat = (AppCompatActivity) context;
    }
    public void onResume() {
        super.onResume();
        mat.setTitle("매칭");
    }

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public static MatchingListItemAdapter adapter;

    public static MypageFragment mypageFragment;

    Button selectMatchButton, randomMatchButton; //매치 선택 버튼
    Fragment matchMap; //랜덤매치 지도 프래그먼트

    ConstraintLayout matchingView, randomMatchingView;

    FloatingActionButton meetCreate; //매치 생성 버튼
    public static ListView listView; //매치 리스트
    public static MatchingFragment fragment;
    int year, month, day;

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

        //지도 프래그먼트를 바인딩
//        matchMap = getChildFragmentManager().findFragmentById(R.id.matchMap);
        //this.mypageFragment.getChildFragmentManager().beginTransaction().hide(matchMap).commit();

        //어댑터에 아이템 적용
        adapter =new MatchingListItemAdapter();
        adapter.addItem(new MatchingListItem("같이 러닝할 사람 구해요", "서울틀별시 영등포구 양화동 1-43",
                "2023년 5월 10일", "18:00", "20", "러닝", "중"));

    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_matching, container, false);

        View v = inflater.inflate(R.layout.fragment_matching, container, false);

        //바인딩 선언
        meetCreate = view.findViewById(R.id.addButton);
        selectMatchButton = view.findViewById(R.id.selectMatchButton);
        randomMatchButton = view.findViewById(R.id.randomMatchButton);
        matchingView = view.findViewById(R.id.matchingView);
        randomMatchingView = view.findViewById(R.id.randomMatchingView);

        selectMatchButton.setOnClickListener(button -> {
            matchingView.setVisibility(View.VISIBLE);
            randomMatchingView.setVisibility(View.GONE);
        });

        randomMatchButton.setOnClickListener(view1 -> {
            matchingView.setVisibility(View.GONE);
            randomMatchingView.setVisibility(View.VISIBLE);
        });
        listView = view.findViewById(R.id.listviewPlogging);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            //아이템 클릭 시 발생하는 이벤트
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent1 = new Intent(getActivity(), MatchingDetail.class);
                Intent intent2 = new Intent(getActivity(), MatchingCreateDetail.class);;

                //아이템 클릭 시 plogging_detail.xml로 이동
                //아이템을 생성했다면 plogging_create_detail.xml로 이동
                if(adapter.getCount() > 1) {
                    startActivity(intent2);
                } else {
                    startActivity(intent1);
                }
            }
        });

        Calendar startDate = Calendar.getInstance();
        startDate.add(Calendar.MONTH,-1);

        Calendar endDate = Calendar.getInstance();
        endDate.add(Calendar.MONTH,1);

        HorizontalCalendar horizontalCalendar = new HorizontalCalendar.Builder( v.getRootView(), R.id.matchCalView)
                .range(startDate, endDate)
                .datesNumberOnScreen(7)
                .build();

        year = startDate.get(Calendar.YEAR);
        month = startDate.get(Calendar.MONTH)+2;
        day = startDate.get(Calendar.DAY_OF_MONTH);

        horizontalCalendar.setCalendarListener(new HorizontalCalendarListener() {
            @Override
            public void onDateSelected(Calendar date, int position) {

                year = date.get(Calendar.YEAR);
                month = date.get(Calendar.MONTH)+1;
                day = date.get(Calendar.DAY_OF_MONTH);
            }
        });

        meetCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), MatchingCreate.class);
                startActivity(intent);
            }
        });

        return view;
    }
}
