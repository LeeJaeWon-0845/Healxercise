package com.example.healxercise;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class mychange extends AppCompatActivity {
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.mychange);

        ImageView Imgchange = (ImageView) findViewById(R.id.Imgchange);

        Button doublecheck = (Button) findViewById(R.id.doublecheck);
        Button passwdchange = (Button) findViewById(R.id.passwdchange);
        Button change = (Button) findViewById(R.id.change);

        Imgchange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (mychange.this,imgchange.class);
                startActivity(intent);
            }
        });

        doublecheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast toast = Toast.makeText(mychange.this,"사용가능한 닉네임입니다",Toast.LENGTH_LONG);
                toast.show();
            }
        });

        passwdchange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (mychange.this,passwdchange.class);
                startActivity(intent);
            }
        });

        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(mychange.this);
                dlg.setTitle("내 정보 수정");
                dlg.setMessage("정보를 수정하시겠습니까?");
                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                });
                dlg.setNegativeButton("취소",null);
                dlg.show();
            }
        });
    }
}
