package com.example.healxercise;

import static com.example.healxercise.R.id.signemail;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;

public class SignUp extends AppCompatActivity {
    public EditText mEmail, mCode, signPasswd, signPasswdCheck, signNickname;
    int random;
    int check_code = 3;
    int check_nick = 3;
    String userEmail, userPW, userNickname;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sign_up);

        mEmail = (EditText) findViewById(R.id.signemail);
        mCode = (EditText) findViewById(R.id.signverifycode);

        Button codeSend = (Button) findViewById(R.id.signcodesend);
        Button verify = (Button) findViewById(R.id.signverify);
        Button checkNick = (Button) findViewById(R.id.nick_signverify);
        Button signup = (Button) findViewById(R.id.signup);
        Button btnReturn = (Button) findViewById(R.id.btnReturn);


        signPasswd = findViewById(R.id.signpasswd);
        signPasswdCheck = findViewById(R.id.signpasswdcheck);
        signNickname = findViewById(R.id.signnickname);

        codeSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mEmail.getText().toString() == null || mEmail.getText().toString().equals("")) {
                    Toast toast = Toast.makeText(SignUp.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
                    toast.show();
                } else {
                    sendMail();
                    Toast toast = Toast.makeText(SignUp.this, "인증번호를 발송하였습니다", Toast.LENGTH_SHORT);
                    toast.show();
                }

            }
        });

        verify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String code = mCode.getText().toString().trim();

                if (code.equals(String.valueOf(random))) {
                    Toast toast = Toast.makeText(SignUp.this, "인증되었습니다", Toast.LENGTH_SHORT);
                    toast.show();
                    verify.setEnabled(false);
                    codeSend.setEnabled(false);
                    mEmail.setEnabled(false);
                    mCode.setEnabled(false);
                    signup.setEnabled(true);
                    check_code = 0;
                } else {
                    Toast toast = Toast.makeText(SignUp.this, "잘못된 인증번호입니다.", Toast.LENGTH_SHORT);
                    toast.show();
                    verify.setEnabled(true);
                    codeSend.setEnabled(true);
                    mEmail.setEnabled(true);
                    mCode.setEnabled(true);
                    check_code = 1;
                }
            }
        });
        checkNick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userNickname = signNickname.getText().toString();

                if (userNickname.equals("")) {
                    Toast toast = Toast.makeText(SignUp.this, "닉네임을 입력하세요", Toast.LENGTH_LONG);
                    toast.show();
                }

                Response.Listener rListener = new Response.Listener<String>() {

                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jResponse = new JSONObject(response);
                            boolean newnickname = jResponse.getBoolean("newnickname");

                            if (newnickname) {
                                Toast toast = Toast.makeText(SignUp.this, "사용가능한 닉네임입니다", Toast.LENGTH_LONG);
                                toast.show();
                                check_nick = 0;
                            } else {
                                Toast toast = Toast.makeText(SignUp.this, "사용중인 닉네임입니다", Toast.LENGTH_LONG);
                                toast.show();
                                check_nick = 1;
                            }
                        } catch (Exception e) {
                            Log.d("chcek_test", e.toString());
                        }
                    }
                };
                NickRequest vRequest = new NickRequest(userNickname, rListener);
                RequestQueue queue = Volley.newRequestQueue(SignUp.this);
                queue.add(vRequest);
            }
        });
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (mEmail.getText().toString() == null || mEmail.getText().toString().equals("")) {
                    Toast toast = Toast.makeText(SignUp.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
                    toast.show();
                } else if (check_code == 1 || check_code == 3) {
                    Toast.makeText(SignUp.this, "이메일 인증을 해주세요", Toast.LENGTH_SHORT).show();
                } else if (signNickname.getText().toString() == null || signNickname.getText().toString().equals("")) {
                    Toast.makeText(SignUp.this, "닉네임을 입력해주세요", Toast.LENGTH_SHORT).show();
                } else if (signPasswd.getText().toString() == null || signPasswd.getText().toString().equals("") ||
                        signPasswdCheck.getText().toString() == null || signPasswdCheck.getText().toString().equals("")) {
                    Toast.makeText(SignUp.this, "비밀번호를 입력해주세요", Toast.LENGTH_SHORT).show();
                } else if (check_nick == 1 || check_nick == 3) {
                    Toast.makeText(SignUp.this, "닉네임 중복 검사를 해주세요", Toast.LENGTH_SHORT).show();
                } else {

                    if (signPasswd.getText().toString().equals(signPasswdCheck.getText().toString())) {
                        AlertDialog.Builder dlg = new AlertDialog.Builder(SignUp.this);
                        dlg.setTitle("회원가입");
                        dlg.setMessage("회원가입 하시겠습니까?");
                        dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                //데이터베이스에 생성
                                userEmail = mEmail.getText().toString();
                                userPW = signPasswd.getText().toString();
                                userNickname = signNickname.getText().toString();

                                Response.Listener rListener = new Response.Listener<String>() {
                                    @Override
                                    public void onResponse(String response) {
                                        try {
                                            JSONObject jResponse = new JSONObject(response);
                                            boolean newID = jResponse.getBoolean("newID");

                                            if (newID) {
                                                if (userPW.length() >= 4) {
                                                    Response.Listener r1Listener = new Response.Listener<String>() {
                                                        @Override
                                                        public void onResponse(String response1) {
                                                            try {

                                                            } catch (Exception e) {
                                                                Log.d("mytest", e.toString());
                                                            }
                                                        }
                                                    };


                                                    RegisterRequest vRequest1 = new RegisterRequest(userEmail, userPW, userNickname, r1Listener);
                                                    RequestQueue queue1 = Volley.newRequestQueue(SignUp.this);
                                                    queue1.add(vRequest1);

                                                    AlertDialog.Builder bulider = new AlertDialog.Builder(SignUp.this);
                                                    AlertDialog dialog1 = bulider.setMessage("회원가입 되었습니다.").setNegativeButton("확인", new DialogInterface.OnClickListener() {
                                                        @Override
                                                        public void onClick(DialogInterface dialog1, int which) {
                                                            finish();
                                                        }
                                                    }).create();
                                                    dialog1.show();
                                                } else {
                                                    Toast.makeText(SignUp.this, "비밀번호를 4자 이상 입력해주세요", Toast.LENGTH_SHORT).show();
                                                }
                                            } else {
                                                AlertDialog.Builder builder = new AlertDialog.Builder(SignUp.this);
                                                AlertDialog dialog = builder.setMessage("이미 가입된 아이디입니다.").setNegativeButton("확인", null).create();
                                                dialog.show();
                                            }
                                        } catch (Exception e) {
                                            Log.d("mytest", e.toString());
                                        }
                                    }
                                };
                                ValidityRequest vRequest = new ValidityRequest(userEmail, rListener);
                                RequestQueue queue = Volley.newRequestQueue(SignUp.this);
                                queue.add(vRequest);

                            }
                        });
                        dlg.setNegativeButton("취소", null);
                        dlg.show();

                    } else
                        Toast.makeText(SignUp.this, "비밀번호가 일치하지 않습니다", Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void sendMail() {

        String mail = mEmail.getText().toString().trim();
        String subject = "Healxercise 회원가입 인증번호 알림";


        int min = 10000;
        int max = 99999;
        random = (int) ((Math.random() * (max - min)) + min);

        String message = "회원가입 인증번호 : " + random;

        // String subject = mEmail.getText().toString().trim();
        //String message = mMessage.getText().toString().trim();

        //Send Mail
        JavaMailAPI javaMailAPI = new JavaMailAPI(this, mail, subject, message);

        javaMailAPI.execute();

    }

}
