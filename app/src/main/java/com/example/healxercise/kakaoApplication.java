package com.example.healxercise;

import android.app.Application;

import com.kakao.sdk.common.KakaoSdk;

public class kakaoApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        //Kakao sdk 초기화
        KakaoSdk.init(this,"27ec2281dcaaf7dbe8b3909e244b3498");
    }
}
