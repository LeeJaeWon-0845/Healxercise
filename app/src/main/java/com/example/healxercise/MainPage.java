package com.example.healxercise;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.FrameLayout;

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
        matchingFragment = new MatchingFragment(mypageFragment);
        homeFragment = new HomeFragment();
        communityFragment = new CommunityFragment();
        mypageFragment = new MypageFragment();

        container = findViewById(R.id.container);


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