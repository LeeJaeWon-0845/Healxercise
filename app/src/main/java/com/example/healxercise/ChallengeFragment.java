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

public class ChallengeFragment extends Fragment {

    private AppCompatActivity ch;
    private Context context;
    public void onAttach(Context context) {
        super.onAttach(context);
        ch = (AppCompatActivity) context;
    }
    public void onResume() {
        super.onResume();
        ch.setTitle("챌린지");
    }
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_challenge, container, false);

        Button startchall = view.findViewById(R.id.startchall);

        startchall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(),Challenging.class);
                startActivity(intent);
            }
        });
        return view;
    }
}
