package com.example.healxercise;


import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class GymFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    private Spinner spinner;
    private ImageButton gymListMap;
    ArrayList<String> location;
    ArrayAdapter<String> arrayAdapter;
    static ListView listView;
    public static GymListItemAdapter adapter;
    ImageButton setLocation;
    public static GymFragment fragment;
    public GymFragment() {
        // Required empty public constructor
    }

    public static GymFragment newInstance(String param1, String param2) {
        fragment = new GymFragment();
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

        location = new ArrayList();
        location.add("서대문구 가좌로 145번길 23");

        adapter = new GymListItemAdapter();
        adapter.addItem(new GymListItem("R.res.drawable.gymimage", "명지 슈퍼보이짐", "5.0", "서대문구 가좌로 145번길 46", "010-5949-xxxx", "2.1km"));
        adapter.addItem(new GymListItem("R.res.drawable.gymimage", "명지 슈퍼보이짐", "5.0", "서대문구 가좌로 145번길 46", "010-5949-xxxx", "2.1km"));
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_gym, container, false);

        arrayAdapter = new ArrayAdapter<>(getActivity().getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, location);
        spinner = v.findViewById(R.id.locationSpinner);
        spinner.setAdapter(arrayAdapter);

        gymListMap = v.findViewById(R.id.locationSet);

        listView = v.findViewById(R.id.listview_gym);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent intent = new Intent(getActivity(), GymDetail.class);
                startActivity(intent);
            }
        });

        gymListMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), gym_location.class);
                startActivity(intent);
            }
        });

        return v;

    }
}