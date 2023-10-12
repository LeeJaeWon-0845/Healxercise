package com.example.healxercise;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import okhttp3.Challenge;

public class ChallengeFragment extends Fragment {

    private LinearLayout ClickedLayout_ch;

    private Context context;

    public void onAttach(Context context) {
        super.onAttach(context);
    }

    public void onResume() {
        super.onResume();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_challenge, container, false);

        Button startchall = view.findViewById(R.id.startchall);
        LinearLayout Linear_situp = view.findViewById(R.id.Linear_situp);
        LinearLayout Linear_squat = view.findViewById(R.id.Linear_squat);
        LinearLayout Linear_pushup = view.findViewById(R.id.Linear_pushup);

        RadioGroup radioGroupOptions = view.findViewById(R.id.radioGroupOptions);
        RadioButton daysoption1 = view.findViewById(R.id.daysoption1);

        daysoption1.setChecked(true);

        ClickedLayout_ch = Linear_situp;
        Linear_situp.setBackgroundResource(R.drawable.select_item);

        Linear_situp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(Linear_situp);
            }
        });

        Linear_squat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(Linear_squat);
            }
        });
        Linear_pushup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                changeBackground(Linear_pushup);
            }
        });

        radioGroupOptions.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.daysoption1) {
                    Toast.makeText(getActivity(), "7일 선택", Toast.LENGTH_SHORT).show();
                } else if (checkedId == R.id.daysoption2) {
                    Toast.makeText(getActivity(), "30일 선택", Toast.LENGTH_SHORT).show();
                } else if (checkedId == R.id.daysoption3) {
                    Toast.makeText(getActivity(), "100일 선택", Toast.LENGTH_SHORT).show();
                }
            }
        });

        startchall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), Challenging.class);
                startActivity(intent);
            }
        });
        return view;
    }

    public void changeBackground(LinearLayout clickedLayout) {
        if (ClickedLayout_ch != null) {
            ClickedLayout_ch.setBackgroundResource(R.drawable.unselect_item);
        }
        clickedLayout.setBackgroundResource(R.drawable.select_item);

        ClickedLayout_ch = clickedLayout;
    }
}
