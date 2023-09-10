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
    private DrawerLayout drawerLayout;
    private ActionBarDrawerToggle drawerToggle;
    FoodFragment foodFragment;
    GymFragment gymFragment;
    CommunityFragment communityFragment;
    HomeFragment homeFragment;
    MatchingFragment matchingFragment;
    FrameLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mainpage);

        TextView mymatching = (TextView) findViewById(R.id.mymatching);
        TextView mypost = (TextView) findViewById(R.id.mypost);
        TextView myinfo = (TextView) findViewById(R.id.myinfo);
        Button btnlogout = (Button) findViewById(R.id.btnlogout);

        foodFragment = new FoodFragment();
        gymFragment = new GymFragment();
        communityFragment = new CommunityFragment();
        homeFragment = new HomeFragment();
        matchingFragment = new MatchingFragment();
        container = findViewById(R.id.container);

        drawerLayout = findViewById(R.id.drawer_layout);
        drawerToggle = new ActionBarDrawerToggle(this,drawerLayout,R.string.navigation_drawer_open, R.string.navigation_drawer_close);

        drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        getSupportFragmentManager().beginTransaction().replace(container.getId(), homeFragment).commit();

        NavigationBarView navigationBarView = findViewById(R.id.bMenu);
        navigationBarView.setSelectedItemId(R.id.home);

        navigationBarView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch(item.getItemId()){
                    case R.id.gym:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), gymFragment).commit();
                        return true;
                    case R.id.matching:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), matchingFragment).commit();
                        return true;
                    case R.id.home:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), homeFragment).commit();
                        return true;
                    case R.id.food:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), foodFragment).commit();
                        return true;
                    case R.id.community:
                        getSupportFragmentManager().beginTransaction().replace(container.getId(), communityFragment).commit();
                        return true;
                }
                return false;
            }
        });
        mymatching.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (MainPage.this,mymatching.class);
                startActivity(intent);
            }
        });
        mypost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (MainPage.this,mypost.class);
                startActivity(intent);
            }
        });
        myinfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (MainPage.this,mychange.class);
                startActivity(intent);
            }
        });
        btnlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(MainPage.this);
                dlg.setTitle("로그아웃");
                dlg.setMessage("로그아웃하시겠습니까?");
                dlg.setPositiveButton("확인",null);
                dlg.setNegativeButton("취소",null);
                dlg.show();
            }
        });
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (drawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}