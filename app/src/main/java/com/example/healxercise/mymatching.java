package com.example.healxercise;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class mymatching extends AppCompatActivity {
    private ListView matchinglist;
    private MatchingListItemAdapter mtadapter;

    @Override
    protected void onResume() {
        super.onResume();
        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(HomeFragment.nickname).child("Matching");

        mtadapter = new MatchingListItemAdapter();
        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot matchSnapshot : snapshot.getChildren())
                {
                    Log.d(matchSnapshot.getKey(),"");
                    String level = matchSnapshot.child("level").getValue(String.class);
                    String location = matchSnapshot.child("location").getValue(String.class);
                    String matchingId = matchSnapshot.child("matchingId").getValue(String.class);
                    String nickname = matchSnapshot.child("nickname").getValue(String.class);
                    String nop = matchSnapshot.child("nop").getValue(String.class);
                    String theDate = matchSnapshot.child("theDate").getValue(String.class);
                    String theHour = matchSnapshot.child("theHour").getValue(String.class);
                    String theMinute = matchSnapshot.child("theMinute").getValue(String.class);
                    String title = matchSnapshot.child("title").getValue(String.class);
                    String workType = matchSnapshot.child("workType").getValue(String.class);


                    mtadapter.addItem(new MatchingListItem(theDate, theHour, theMinute, workType, level, nop, title, location, nickname, matchingId));
                }
                matchinglist.setAdapter(mtadapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });
    }

    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.mymatching);

        matchinglist = (ListView) findViewById(R.id.matchinglist);

        mtadapter = new MatchingListItemAdapter();
        matchinglist.setAdapter(mtadapter);

        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);

        title.setText("내 매칭 목록");

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

    }
}

