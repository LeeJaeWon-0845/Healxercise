package com.example.healxercise;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.google.android.material.navigation.NavigationBarView;

public class MainPage extends AppCompatActivity {
    ChallengeFragment challengeFragment;
    CommunityFragment communityFragment;
    HomeFragment homeFragment;
    MatchingFragment matchingFragment;

    MypageFragment mypageFragment;
    FrameLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mainpage);

        challengeFragment = new ChallengeFragment();
        matchingFragment = new MatchingFragment();
        homeFragment = new HomeFragment();
        communityFragment = new CommunityFragment();
        mypageFragment = new MypageFragment();

        container = findViewById(R.id.container);


//        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        getSupportFragmentManager().beginTransaction().replace(container.getId(), homeFragment).commit();

        NavigationBarView navigationBarView = findViewById(R.id.bMenu);
        navigationBarView.setSelectedItemId(R.id.home);

        navigationBarView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch(item.getItemId()){
                    case R.id.challenge:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), challengeFragment).commit();
                        return true;
                    case R.id.matching:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), matchingFragment).commit();
                        return true;
                    case R.id.home:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), homeFragment).commit();
                        return true;
                    case R.id.community:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), communityFragment).commit();
                        return true;
                    case R.id.mypage:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), mypageFragment).commit();
                        return true;
                }
                return false;
            }
        });
    }
}