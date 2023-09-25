package com.example.healxercise;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private AppCompatActivity hm;

    public void onAttach(Context context) {
        super.onAttach(context);
        hm = (AppCompatActivity) context;
    }
    public void onResume() {
        super.onResume();
        hm.setTitle("홈");
    }
    ViewPager2 viewPager2;
    ItemAdapter itemAdapter;

    int[] images= {R.drawable.viewpager_event,R.drawable.viewpager_event,R.drawable.viewpager_event,R.drawable.viewpager_event};
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        LinearLayout weigthCircle = (LinearLayout)view.findViewById(R.id.weight_circle);
        LinearLayout muscleCircle = (LinearLayout)view.findViewById(R.id.muscle_circle);
        LinearLayout fatCircle = (LinearLayout)view.findViewById(R.id.fat_circle);
        LinearLayout mychall = (LinearLayout)view.findViewById(R.id.mychall);
        TextView recordbtn = (TextView) view.findViewById(R.id.recodebtn);

        viewPager2 = view.findViewById(R.id.viewPager2);
        itemAdapter = new ItemAdapter(images);

        viewPager2.setAdapter(itemAdapter);

        mychall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(),MyChallenge.class);
                startActivity(intent);
            }
        });
        weigthCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(),WeightChart.class);
                startActivity(intent);
            }
        });
        muscleCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(),MuscleChart.class);
                startActivity(intent);
            }
        });
        fatCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(),FatChart.class);
                startActivity(intent);

            }
        });
        recordbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),Recode.class);
                startActivity(intent);
            }
        });

        return view;
    }
}