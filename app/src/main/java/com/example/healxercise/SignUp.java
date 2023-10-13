package com.example.healxercise;

import static com.example.healxercise.R.id.signemail;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class SignUp extends AppCompatActivity {
    public EditText mEmail, mCode;
    int random;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sign_up);

        mEmail = (EditText) findViewById(R.id.signemail);
        mCode = (EditText) findViewById(R.id.signverifycode);

        Button codesend = (Button) findViewById(R.id.signcodesend);
        Button verify = (Button) findViewById(R.id.signverify);
        Button signup = (Button) findViewById(R.id.signup);
        Button btnReturn = (Button) findViewById(R.id.btnReturn);

        EditText signpasswd, signpasswdcheck, signnickname;

        signpasswd = findViewById(R.id.signpasswd);
        signpasswdcheck = findViewById(R.id.signpasswdcheck);
        signnickname = findViewById(R.id.signnickname);
/*
        codesend.setOnClickListener(new View.OnClickListener() {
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
                    codesend.setEnabled(false);
                    mEmail.setEnabled(false);
                    mCode.setEnabled(false);
                    signup.setEnabled(true);

                } else {
                    Toast toast = Toast.makeText(SignUp.this, "잘못된 인증번호입니다.", Toast.LENGTH_SHORT);
                    toast.show();
                    verify.setEnabled(true);
                    codesend.setEnabled(true);
                    mEmail.setEnabled(true);
                    mCode.setEnabled(true);
                }
            }
        });
*/
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), welcome.class);
                startActivity(intent);
/*
                if (signnickname.getText().toString() == null || signnickname.getText().toString().equals(""))
                {
                    Toast.makeText(SignUp.this, "닉네임을 입력해주세요", Toast.LENGTH_SHORT).show();
                }
                else if (signpasswd.getText().toString() == null || signpasswd.getText().toString().equals("") ||
                        signpasswdcheck.getText().toString() == null || signpasswdcheck.getText().toString().equals(""))
                {
                    Toast.makeText(SignUp.this, "비밀번호를 입력해주세요", Toast.LENGTH_SHORT).show();
                }
                else
                {

                    if (signpasswd.getText().toString().equals(signpasswdcheck.getText().toString())) {
                        AlertDialog.Builder dlg = new AlertDialog.Builder(SignUp.this);

                        dlg.setTitle("회원가입");
                        dlg.setMessage("회원가입 하시겠습니까?");
                        dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                //데이터베이스에 생성
                                finish();
                            }
                        });
                        dlg.setNegativeButton("취소", null);
                        dlg.show();

                    } else
                        Toast.makeText(SignUp.this, "비밀번호가 일치하지 않습니다", Toast.LENGTH_SHORT).show();
                }*/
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
