package com.example.healxercise;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MypageFragment extends Fragment {

    private AppCompatActivity myp;

    public void onAttach(Context context) {
        super.onAttach(context);
        myp = (AppCompatActivity) context;
    }
    public void onResume() {
        super.onResume();
        myp.setTitle("마이페이지");
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mypage, container, false);

        TextView mymatching = (TextView) view.findViewById(R.id.mymatching);
        TextView mypost = (TextView)view.findViewById(R.id.mypost);
        TextView myinfo = (TextView)view.findViewById(R.id.myinfo);
        Button btnlogout = (Button)view.findViewById(R.id.btnlogout);
        mymatching.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),mymatching.class);
                startActivity(intent);
            }
        });
        mypost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),mypost.class);
                startActivity(intent);
            }
        });
        myinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),mychange.class);
                startActivity(intent);
            }
        });
        btnlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(getContext());
                dlg.setTitle("로그아웃");
                dlg.setMessage("로그아웃하시겠습니까?");
                dlg.setPositiveButton("확인",null);
                dlg.setNegativeButton("취소",null);
                dlg.show();
            }
        });
        return view;
    }
}
