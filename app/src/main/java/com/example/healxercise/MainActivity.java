package com.example.healxercise;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.splashscreen.SplashScreen;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.user.UserApiClient;
import com.kakao.sdk.user.model.User;

import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.user.UserApiClient;
import com.kakao.sdk.user.model.User;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

public class MainActivity extends AppCompatActivity {
    public ImageView login_kakao;
    EditText edID, edPW;
    public static String nickname;
    public static String email;
    public static boolean kakaoState = false;
    byte[] byteArray;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Button btnSignUp = (Button) findViewById(R.id.btnSignUp);
        Button btnFindPw = (Button) findViewById(R.id.btnFindPw);
        Button btnLogin = (Button) findViewById(R.id.btnLogin);

        edID = findViewById(R.id.edID);
        edPW = findViewById(R.id.edPW);

        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SignUp.class);
                startActivity(intent);
            }
        });
        btnFindPw.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FindPw.class);
                startActivity(intent);
            }
        });
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MainPage.class);
                startActivity(intent);


//                String id, pw;
//                id = edID.getText().toString();
//                email = id;
//                pw = edPW.getText().toString();
//
//                if (id.length() == 0 || pw.length() == 0) {
//                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
//                    AlertDialog dialog = builder.setMessage("아이디와 비밀번호를 입력해주세요").setNegativeButton("확인", null).create();
//                    dialog.show();
//                } else {
//                    Response.Listener rListener = new Response.Listener<String>() {
//                        @Override
//                        public void onResponse(String response) {
//                            try {
//                                JSONObject jResponse = new JSONObject(response);
//                                String existID = jResponse.getString("nickname");
//                                nickname = existID;
//                                Log.d("nickname : ", nickname);
//
//                                if ((existID != "null")&&((edPW.getText().toString().equals("0")))) {
//                                    Intent intent = new Intent(MainActivity.this, MainPage.class);
//                                    startActivity(intent);
//
//                                } else {
//                                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
//                                    AlertDialog dialog = builder.setMessage("아이디 또는 비밀번호가 존재하지 않습니다.").setNegativeButton("확인", null).create();
//                                    dialog.show();
//                                }
//                            } catch (Exception e) {
//                                Log.d("mytest", e.toString());
//                            }
//                        }
//                    };
//                    UserValidity vRequest = new UserValidity(id, pw, rListener);
//                    RequestQueue queue = Volley.newRequestQueue(MainActivity.this);
//                    queue.add(vRequest);
//
//                }
//                edID.setText("");
//                edPW.setText("");
            }
        });


        login_kakao = findViewById(R.id.btn_kakaoLogin);

        Log.d("getKeyHash", "" + getKeyHash(MainActivity.this));

        Function2<OAuthToken, Throwable, Unit> callback = new Function2<OAuthToken, Throwable, Unit>() {
            @Override
            public Unit invoke(OAuthToken oAuthToken, Throwable throwable) {
                updateKakaoLoginUi();
                return null;
            }
        };

        login_kakao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserApiClient.getInstance().isKakaoTalkLoginAvailable(MainActivity.this)) {
                    UserApiClient.getInstance().loginWithKakaoTalk(MainActivity.this, callback);
                } else {
                    UserApiClient.getInstance().loginWithKakaoAccount(MainActivity.this, callback);
                }

            }
        });
    }

    public static String getKeyHash(final Context context) {
        PackageManager pm = context.getPackageManager();
        try {
            PackageInfo packageInfo = pm.getPackageInfo(context.getPackageName(), PackageManager.GET_SIGNATURES);
            if (packageInfo == null)
                return null;
            for (Signature signature : packageInfo.signatures) {
                try {
                    MessageDigest md = MessageDigest.getInstance("SHA");
                    md.update(signature.toByteArray());
                    return android.util.Base64.encodeToString(md.digest(), Base64.NO_WRAP);
                } catch (NoSuchAlgorithmException e) {
                    e.printStackTrace();
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }


    private void updateKakaoLoginUi() {
        UserApiClient.getInstance().me(new Function2<User, Throwable, Unit>() {
            @Override
            public Unit invoke(User user, Throwable throwable) {
                if (user != null) {
                    Log.d(null, "invoke: id" + user.getId());
                    Log.d(null, "invoke: email" + user.getKakaoAccount().getEmail());
                    Log.d(null, "invoke: nickname" + user.getKakaoAccount().getProfile().getNickname());
                    Log.d(null, "invoke: gerder" + user.getKakaoAccount().getGender());
                    Log.d(null, "invoke: age" + user.getKakaoAccount().getAgeRange());
                    email = user.getKakaoAccount().getEmail();
                    nickname = user.getKakaoAccount().getProfile().getNickname();
                    kakaoState = true;

                    System.out.println(email);
                    System.out.println(nickname);

                    Response.Listener rListener = new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            try {
                                JSONObject jResponse = new JSONObject(response);
                                boolean newID = jResponse.getBoolean("newID");

                                if (newID) {
                                    Response.Listener r1Listener = new Response.Listener<String>() {
                                        @Override
                                        public void onResponse(String response1) {
                                            try {

                                            } catch (Exception e) {
                                                Log.d("mytest", e.toString());
                                            }
                                        }
                                    };
                                    Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.profile_image, null);
                                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    bitmap = Bitmap.createScaledBitmap(bitmap, 500, 500, true); //너무큰파일 업로드 불가능해서 고침
                                    bitmap.compress(Bitmap.CompressFormat.PNG, 10, byteArrayOutputStream);
                                    byteArray = byteArrayOutputStream.toByteArray();
                                    String image = Base64.encodeToString(byteArray, Base64.DEFAULT);

                                    KakaoRegisterRequest vRequest1 = new KakaoRegisterRequest(email, nickname, image, r1Listener);
                                    RequestQueue queue1 = Volley.newRequestQueue(MainActivity.this);
                                    queue1.add(vRequest1);

                                    Intent intent = new Intent(MainActivity.this, MainPage.class);
                                    startActivity(intent);

                                } else {
                                    Intent intent = new Intent(MainActivity.this, MainPage.class);
                                    startActivity(intent);
                                }
                            } catch (Exception e) {
                                Log.d("mytest", e.toString());
                            }
                        }
                    };
                    ValidityRequest vRequest = new ValidityRequest(email, rListener);
                    RequestQueue queue = Volley.newRequestQueue(MainActivity.this);
                    queue.add(vRequest);

                } else {
                    Log.d(null, "로그인이 안되어있넹");
                }
                return null;
            }
        });

    }
}