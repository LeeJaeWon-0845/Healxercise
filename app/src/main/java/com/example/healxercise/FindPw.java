package com.example.healxercise;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class FindPw extends AppCompatActivity {
    public EditText email,mCode;
    String userPW,userEmail;
    int random;
    int check_code = 3;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.findpw);

        Button codesend = (Button) findViewById(R.id.codesend);
        Button verify = (Button) findViewById(R.id.verify);
        Button passwdchange = (Button) findViewById(R.id.passwdchange);
        Button btnReturn = (Button) findViewById(R.id.btnReturn);
        EditText passwd = (EditText)findViewById(R.id.passwd);
        EditText passwdcheck = (EditText)findViewById(R.id.passwdcheck);

        email = (EditText)findViewById(R.id.email);
        mCode = (EditText)findViewById(R.id.verifycode);

        codesend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (email.getText().toString() == null || email.getText().toString().equals("")) {
                    Toast toast = Toast.makeText(FindPw.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
                    toast.show();
                } else {
                    sendMail();
                    Toast toast = Toast.makeText(FindPw.this, "인증번호를 발송하였습니다", Toast.LENGTH_SHORT);
                    toast.show();
                }
            }
        });

        verify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String code = mCode.getText().toString().trim();

                if (code.equals(String.valueOf(random))) {
                    Toast toast = Toast.makeText(FindPw.this, "인증되었습니다", Toast.LENGTH_SHORT);
                    toast.show();
                    verify.setEnabled(false);
                    codesend.setEnabled(false);
                    email.setEnabled(false);
                    mCode.setEnabled(false);
                    passwdchange.setEnabled(true);
                    check_code = 0;
                } else {
                    Toast toast = Toast.makeText(FindPw.this, "잘못된 인증번호입니다.", Toast.LENGTH_SHORT);
                    toast.show();
                    verify.setEnabled(true);
                    codesend.setEnabled(true);
                    email.setEnabled(true);
                    mCode.setEnabled(true);
                    check_code = 1;
                }
            }
        });

        passwdchange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (email.getText().toString() == null || email.getText().toString().equals("")) {
                    Toast toast = Toast.makeText(FindPw.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
                    toast.show();
                } else if (check_code== 1 || check_code == 3 ) {
                    Toast.makeText(FindPw.this, "이메일 인증을 해주세요", Toast.LENGTH_SHORT).show();
                } else if (passwd.getText().toString() == null || passwd.getText().toString().equals("") ||
                        passwdcheck.getText().toString() == null || passwdcheck.getText().toString().equals(""))
                {
                    Toast.makeText(FindPw.this, "비밀번호를 입력해주세요", Toast.LENGTH_SHORT).show();
                }
                else {
                    if(passwd.getText().toString().equals(passwdcheck.getText().toString()))
                    {
                        AlertDialog.Builder dlg = new AlertDialog.Builder(FindPw.this);
                        dlg.setTitle("비밀번호 변겅");
                        dlg.setMessage("비밀번호를 수정하시겠습니까?");
                        dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                userPW = passwd.getText().toString();
                                userEmail = email.getText().toString();
                                Response.Listener rListener = new Response.Listener<String>() {
                                    @Override
                                    public void onResponse(String response) {
                                        try {
                                            JSONObject jResponse = new JSONObject(response);
                                            boolean newID = jResponse.getBoolean("newID");

                                            if (newID) {	//아이디가 없으면
                                                AlertDialog.Builder builder = new AlertDialog.Builder(FindPw.this);
                                                AlertDialog dialog = builder.setMessage("존재하지 않는 아이디입니다.").setNegativeButton("확인", null).create();
                                                dialog.show();
                                            } else {	//아이디가 있으면
                                                userPW = passwd.getText().toString();
                                                userEmail = email.getText().toString();
                                                Response.Listener r1Listener = new Response.Listener<String>() {
                                                    @Override
                                                    public void onResponse(String response1) {
                                                        try {

                                                        } catch (Exception e) {
                                                            Log.d("mytest", e.toString());
                                                        }
                                                    }
                                                };
                                                PWChangeRequest vRequest1 = new PWChangeRequest(userPW,userEmail,r1Listener);
                                                RequestQueue queue1 = Volley.newRequestQueue(FindPw.this);
                                                queue1.add(vRequest1);

                                                AlertDialog.Builder bulider = new AlertDialog.Builder(FindPw.this);
                                                AlertDialog dialog1 = bulider.setMessage("비밀번호가 변경되었습니다.").setNegativeButton("확인", new DialogInterface.OnClickListener() {
                                                    @Override
                                                    public void onClick(DialogInterface dialog1, int which) {
                                                        finish();
                                                    }
                                                }).create();
                                                dialog1.show();
                                            }
                                        } catch (Exception e) {
                                            Log.d("mytest", e.toString());
                                        }
                                    }
                                };
                                ValidityRequest vRequest = new ValidityRequest(userEmail, rListener);
                                RequestQueue queue = Volley.newRequestQueue(FindPw.this);
                                queue.add(vRequest);

                            }
                        });
                        dlg.setNegativeButton("취소", null);
                        dlg.show();
                    }
                    else
                    {
                        Toast.makeText(FindPw.this, "비밀번호가 일치하지 않습니다", Toast.LENGTH_SHORT).show();
                    }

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

        String mail = email.getText().toString().trim();
        String subject = "Healxercise 비밀번호 찾기 인증번호 알림";


        int min = 10000;
        int max = 99999;
        random = (int) ((Math.random() * (max - min)) + min);

        String message = "비밀번호 찾기 인증번호 : " + random;

        //Send Mail
        JavaMailAPI javaMailAPI = new JavaMailAPI(this, mail, subject, message);

        javaMailAPI.execute();

    }
}