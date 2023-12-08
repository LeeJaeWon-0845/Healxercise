package com.example.healxercise;

import static java.security.AccessController.*;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.InputType;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Map;

public class SignUp extends AppCompatActivity {

    private FirebaseAuth mFirebaseAuth; //파이어베이스 인증
    private DatabaseReference mDatabaseRef; //실시간
    public static EditText mEmail, signpasswd, signnickname;

    public static boolean signupCheck = false;
    private EditText mCode, signpasswdcheck;

    public static String userEmail, userPW, userNickname;
    int random;

    int check_code = 3;
    int check_nick = 3;
    byte[] byteArray;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sign_up);

        mFirebaseAuth = FirebaseAuth.getInstance();
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");

        mEmail = (EditText) findViewById(R.id.signemail);
        mCode = (EditText) findViewById(R.id.signverifycode);
        signpasswd = findViewById(R.id.signpasswd);
        signpasswdcheck = findViewById(R.id.signpasswdcheck);
        signnickname = findViewById(R.id.signnickname);

        Button signcodesend = (Button) findViewById(R.id.signcodesend);
        Button signverify = (Button) findViewById(R.id.signverify);
        Button checknick = (Button) findViewById(R.id.nick_signverify);
        Button signup = (Button) findViewById(R.id.signup);
        Button btnReturn = (Button) findViewById(R.id.btnReturn);
        CheckBox check1 = findViewById(R.id.check1);
        CheckBox check2 = findViewById(R.id.check2);

        signcodesend.setOnClickListener(new View.OnClickListener() {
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

        signverify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String code = mCode.getText().toString().trim();

                if (code.equals(String.valueOf(random))) {
                    Toast toast = Toast.makeText(SignUp.this, "인증되었습니다", Toast.LENGTH_SHORT);
                    toast.show();
                    signverify.setEnabled(false);
                    signcodesend.setEnabled(false);
                    mEmail.setEnabled(false);
                    mCode.setEnabled(false);
                    signup.setEnabled(true);
                    check_code = 0;

                } else {
                    Toast toast = Toast.makeText(SignUp.this, "잘못된 인증번호입니다.", Toast.LENGTH_SHORT);
                    toast.show();
                    signverify.setEnabled(true);
                    signcodesend.setEnabled(true);
                    mEmail.setEnabled(true);
                    mCode.setEnabled(true);
                    check_code = 1;
                }
            }
        });

        checknick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userNickname = signnickname.getText().toString();

                if (userNickname.equals("")) {
                    Toast toast = Toast.makeText(SignUp.this, "닉네임을 입력하세요", Toast.LENGTH_LONG);
                    toast.show();
                } else {
                    mDatabaseRef.child("UserNicknameList").child(userNickname).child("nickname").addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            String value = snapshot.getValue(String.class);
                            if (value != null) {
                                Toast.makeText(getApplicationContext(), userNickname + "은 사용중인 닉네임입니다.", Toast.LENGTH_SHORT).show();//토스메세지 출력
                                check_nick = 1;
                            } else {
                                Toast toast = Toast.makeText(SignUp.this, userNickname + "은 사용가능한 닉네임입니다", Toast.LENGTH_LONG);
                                toast.show();
                                check_nick = 0;
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError databaseError) {
                            // 디비를 가져오던중 에러 발생 시
                            Log.e("MainActivity", String.valueOf(databaseError.toException())); // 에러문 출력
                        }
                    });
                }
            }
        });
        check1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (check1.isChecked()) {
                    signpasswd.setInputType(InputType.TYPE_CLASS_TEXT);
                    //EditText_Pass.setTransformationMethod(null);
                } else {
                    signpasswd.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    // EditText_Pass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });
        check2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (check2.isChecked()) {
                    signpasswdcheck.setInputType(InputType.TYPE_CLASS_TEXT);
                    //EditText_Pass.setTransformationMethod(null);
                } else {
                    signpasswdcheck.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    // EditText_Pass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                }
            }
        });
        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                userEmail = mEmail.getText().toString().trim();
                userPW = signpasswd.getText().toString().trim();
                userNickname = signnickname.getText().toString().trim();

                if (mEmail.getText().toString() == null || mEmail.getText().toString().equals("")) {
                    Toast toast = Toast.makeText(SignUp.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
                    toast.show();
                } else if (check_code == 1 || check_code == 3) {
                    Toast.makeText(SignUp.this, "이메일 인증을 해주세요", Toast.LENGTH_SHORT).show();
                } else if (signnickname.getText().toString() == null || signnickname.getText().toString().equals("")) {
                    Toast.makeText(SignUp.this, "닉네임을 입력해주세요", Toast.LENGTH_SHORT).show();
                } else if (signpasswd.getText().toString() == null || signpasswd.getText().toString().equals("") ||
                        signpasswdcheck.getText().toString() == null || signpasswdcheck.getText().toString().equals("")) {
                    Toast.makeText(SignUp.this, "비밀번호를 입력해주세요", Toast.LENGTH_SHORT).show();
                } else if (check_nick == 1 || check_nick == 3) {
                    Toast.makeText(SignUp.this, "닉네임 중복 검사를 해주세요", Toast.LENGTH_SHORT).show();
                } else if (!signpasswd.getText().toString().equals(signpasswdcheck.getText().toString())) {
                    Toast.makeText(SignUp.this, "비밀번호가 일치하지 않습니다", Toast.LENGTH_SHORT).show();
                } else if (signpasswd.getText().toString().length()<6) {
                    Toast.makeText(SignUp.this, "비밀번호를  6자리 이상 입력해주세요", Toast.LENGTH_SHORT).show();
                } else {
                    signupCheck = true;
                    Intent intent = new Intent(getApplicationContext(), welcome.class);
                    startActivity(intent);
                }
            }
        });

//        signup.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//               if (mEmail.getText().toString() == null || mEmail.getText().toString().equals("")) {
//                    Toast toast = Toast.makeText(SignUp.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
//                    toast.show();
//                } else if (check_code== 1 || check_code == 3 ) {
//                    Toast.makeText(SignUp.this, "이메일 인증을 해주세요", Toast.LENGTH_SHORT).show();
//                } else if (signnickname.getText().toString() == null || signnickname.getText().toString().equals("")) {
//                    Toast.makeText(SignUp.this, "닉네임을 입력해주세요", Toast.LENGTH_SHORT).show();
//                } else if (signpasswd.getText().toString() == null || signpasswd.getText().toString().equals("") ||
//                        signpasswdcheck.getText().toString() == null || signpasswdcheck.getText().toString().equals("")) {
//                    Toast.makeText(SignUp.this, "비밀번호를 입력해주세요", Toast.LENGTH_SHORT).show();
//                } else if (check_nick== 1 || check_nick == 3 ) {
//                    Toast.makeText(SignUp.this, "닉네임 중복 검사를 해주세요", Toast.LENGTH_SHORT).show();
//                } else {
//
//                    if (signpasswd.getText().toString().equals(signpasswdcheck.getText().toString())) {
//                        AlertDialog.Builder dlg = new AlertDialog.Builder(SignUp.this);
//                        dlg.setTitle("회원가입");
//                        dlg.setMessage("회원가입 하시겠습니까?");
//                        dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
//                            @Override
//                            public void onClick(DialogInterface dialog, int which) {
//                                //데이터베이스에 생성
//                                userEmail = mEmail.getText().toString();
//                                userPW = signpasswd.getText().toString();
//                                userNickname = signnickname.getText().toString();

//                                Response.Listener rListener = new Response.Listener<String>() {
//                                    @Override
//                                    public void onResponse(String response) {
//                                        try {
//                                            JSONObject jResponse = new JSONObject(response);
//                                            boolean newID = jResponse.getBoolean("newID");
//
//                                            if (newID) {
//                                                if(userPW.length()>=4) {
//                                                    Response.Listener r1Listener = new Response.Listener<String>() {
//                                                        @Override
//                                                        public void onResponse(String response1) {
//                                                            try {
//
//                                                            } catch (Exception e) {
//                                                                Log.d("mytest", e.toString());
//                                                            }
//                                                        }
//                                                    };
//
//                                                    Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.profile_image, null);
//                                                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
//                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//                                                    bitmap = Bitmap.createScaledBitmap(bitmap, 500, 500, true); //너무큰파일 업로드 불가능해서 고침
//                                                    bitmap.compress(Bitmap.CompressFormat.PNG, 10, byteArrayOutputStream);
//                                                    byteArray = byteArrayOutputStream.toByteArray();
//                                                    String image = Base64.encodeToString(byteArray, Base64.DEFAULT);
//
//                                                    RegisterRequest vRequest1 = new RegisterRequest(userEmail, userPW, userNickname, image, r1Listener);
//                                                    RequestQueue queue1 = Volley.newRequestQueue(SignUp.this);
//                                                    queue1.add(vRequest1);
//
//                                                    AlertDialog.Builder bulider = new AlertDialog.Builder(SignUp.this);
//                                                    AlertDialog dialog1 = bulider.setMessage("회원가입 되었습니다.").setNegativeButton("확인", new DialogInterface.OnClickListener() {
//                                                        @Override
//                                                        public void onClick(DialogInterface dialog1, int which) {
//                                                            finish();
//                                                        }
//                                                    }).create();
//                                                    dialog1.show();
//                                                }
//                                                else{
//                                                    Toast.makeText(SignUp.this, "비밀번호를 4자 이상 입력해주세요", Toast.LENGTH_SHORT).show();
//                                                }
//                                            } else {
//                                                AlertDialog.Builder builder = new AlertDialog.Builder(SignUp.this);
//                                                AlertDialog dialog = builder.setMessage("이미 가입된 아이디입니다.").setNegativeButton("확인", null).create();
//                                                dialog.show();
//                                            }
//                                        } catch (Exception e) {
//                                            Log.d("mytest", e.toString());
//                                        }
//                                    }
//                                };
//                            }
//                        });
//                        dlg.setNegativeButton("취소", null);
//                        dlg.show();
//
//                    } else
//                        Toast.makeText(SignUp.this, "비밀번호가 일치하지 않습니다", Toast.LENGTH_SHORT).show();
//                }
//            }
//        });
        //        signup.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//               if (mEmail.getText().toString() == null || mEmail.getText().toString().equals("")) {
//                    Toast toast = Toast.makeText(SignUp.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
//                    toast.show();
//                } else if (check_code== 1 || check_code == 3 ) {
//                    Toast.makeText(SignUp.this, "이메일 인증을 해주세요", Toast.LENGTH_SHORT).show();
//                } else if (signnickname.getText().toString() == null || signnickname.getText().toString().equals("")) {
//                    Toast.makeText(SignUp.this, "닉네임을 입력해주세요", Toast.LENGTH_SHORT).show();
//                } else if (signpasswd.getText().toString() == null || signpasswd.getText().toString().equals("") ||
//                        signpasswdcheck.getText().toString() == null || signpasswdcheck.getText().toString().equals("")) {
//                    Toast.makeText(SignUp.this, "비밀번호를 입력해주세요", Toast.LENGTH_SHORT).show();
//                } else if (check_nick== 1 || check_nick == 3 ) {
//                    Toast.makeText(SignUp.this, "닉네임 중복 검사를 해주세요", Toast.LENGTH_SHORT).show();
//                } else {
//
//                    if (signpasswd.getText().toString().equals(signpasswdcheck.getText().toString())) {
//                        AlertDialog.Builder dlg = new AlertDialog.Builder(SignUp.this);
//                        dlg.setTitle("회원가입");
//                        dlg.setMessage("회원가입 하시겠습니까?");
//                        dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
//                            @Override
//                            public void onClick(DialogInterface dialog, int which) {
//                                //데이터베이스에 생성
//                                userEmail = mEmail.getText().toString();
//                                userPW = signpasswd.getText().toString();
//                                userNickname = signnickname.getText().toString();

//                                Response.Listener rListener = new Response.Listener<String>() {
//                                    @Override
//                                    public void onResponse(String response) {
//                                        try {
//                                            JSONObject jResponse = new JSONObject(response);
//                                            boolean newID = jResponse.getBoolean("newID");
//
//                                            if (newID) {
//                                                if(userPW.length()>=4) {
//                                                    Response.Listener r1Listener = new Response.Listener<String>() {
//                                                        @Override
//                                                        public void onResponse(String response1) {
//                                                            try {
//
//                                                            } catch (Exception e) {
//                                                                Log.d("mytest", e.toString());
//                                                            }
//                                                        }
//                                                    };
//
//                                                    Drawable drawable = ResourcesCompat.getDrawable(getResources(), R.drawable.profile_image, null);
//                                                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
//                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//                                                    bitmap = Bitmap.createScaledBitmap(bitmap, 500, 500, true); //너무큰파일 업로드 불가능해서 고침
//                                                    bitmap.compress(Bitmap.CompressFormat.PNG, 10, byteArrayOutputStream);
//                                                    byteArray = byteArrayOutputStream.toByteArray();
//                                                    String image = Base64.encodeToString(byteArray, Base64.DEFAULT);
//
//                                                    RegisterRequest vRequest1 = new RegisterRequest(userEmail, userPW, userNickname, image, r1Listener);
//                                                    RequestQueue queue1 = Volley.newRequestQueue(SignUp.this);
//                                                    queue1.add(vRequest1);
//
//                                                    AlertDialog.Builder bulider = new AlertDialog.Builder(SignUp.this);
//                                                    AlertDialog dialog1 = bulider.setMessage("회원가입 되었습니다.").setNegativeButton("확인", new DialogInterface.OnClickListener() {
//                                                        @Override
//                                                        public void onClick(DialogInterface dialog1, int which) {
//                                                            finish();
//                                                        }
//                                                    }).create();
//                                                    dialog1.show();
//                                                }
//                                                else{
//                                                    Toast.makeText(SignUp.this, "비밀번호를 4자 이상 입력해주세요", Toast.LENGTH_SHORT).show();
//                                                }
//                                            } else {
//                                                AlertDialog.Builder builder = new AlertDialog.Builder(SignUp.this);
//                                                AlertDialog dialog = builder.setMessage("이미 가입된 아이디입니다.").setNegativeButton("확인", null).create();
//                                                dialog.show();
//                                            }
//                                        } catch (Exception e) {
//                                            Log.d("mytest", e.toString());
//                                        }
//                                    }
//                                };
//                            }
//                        });
//                        dlg.setNegativeButton("취소", null);
//                        dlg.show();
//
//                    } else
//                        Toast.makeText(SignUp.this, "비밀번호가 일치하지 않습니다", Toast.LENGTH_SHORT).show();
//                }
//            }
//        });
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

        //Send Mail
        JavaMailAPI javaMailAPI = new JavaMailAPI(this, mail, subject, message);

        javaMailAPI.execute();

    }
}
