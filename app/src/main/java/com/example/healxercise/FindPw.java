package com.example.healxercise;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.json.JSONObject;

public class FindPw extends AppCompatActivity {
    public EditText email,mCode;
    String userPW,userEmail;
    int random;
    int check_code = 3;

    private FirebaseAuth mFirebaseAuth; //파이어베이스 인증
    private DatabaseReference mDatabaseRef; //실시간
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.findpw);

        mFirebaseAuth = FirebaseAuth.getInstance();
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");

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
                    //Toast toast = Toast.makeText(FindPw.this, "인증번호를 발송하였습니다", Toast.LENGTH_SHORT);
                    //toast.show();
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
        //        if (email.getText().toString() == null || email.getText().toString().equals("")) {
        //            Toast toast = Toast.makeText(FindPw.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
        //            toast.show();
        //        } else if (check_code== 1 || check_code == 3 ) {
        //            Toast.makeText(FindPw.this, "이메일 인증을 해주세요", Toast.LENGTH_SHORT).show();
        //        } else if (passwd.getText().toString() == null || passwd.getText().toString().equals("") ||
        //                passwdcheck.getText().toString() == null || passwdcheck.getText().toString().equals(""))
        //        {
        //            Toast.makeText(FindPw.this, "비밀번호를 입력해주세요", Toast.LENGTH_SHORT).show();
        //        }
        //        else
                {
                    if(passwd.getText().toString().equals(passwdcheck.getText().toString()))
                    {
                        AlertDialog.Builder dlg = new AlertDialog.Builder(FindPw.this);
                        dlg.setTitle("비밀번호 변경");
                        dlg.setMessage("비밀번호를 수정하시겠습니까?");
                        dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                userPW = passwd.getText().toString();
                                userEmail = email.getText().toString();

                                mFirebaseAuth = FirebaseAuth.getInstance();

//                                mDatabaseRef.child("UserAccount").child(userEmail).child("email").addListenerForSingleValueEvent(new ValueEventListener() {
//                                    @Override
//                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
//                                        String value = snapshot.getValue(String.class);
//                                        if (value != null) {
//                                            Toast.makeText(FindPw.this, "이메일 있는거", Toast.LENGTH_SHORT).show();
//                                        } else {
//                                            Toast.makeText(FindPw.this, "이메일 없는거", Toast.LENGTH_SHORT).show();
//                                        }
//                                    }
//
//                                    @Override
//                                    public void onCancelled(@NonNull DatabaseError databaseError) {
//                                        // 디비를 가져오던중 에러 발생 시
//                                        Log.e("MainActivity", String.valueOf(databaseError.toException())); // 에러문 출력
//                                    }
//                                });

                                finish();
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