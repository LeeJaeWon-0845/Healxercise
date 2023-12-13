package com.example.healxercise;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Locale;

public class welcome extends AppCompatActivity {

    private FirebaseAuth mFirebaseAuth; //파이어베이스 인증
    private DatabaseReference mDatabaseRef; //실시간
    TextView welcomeText;
    EditText inHeight, inWeight; //키, 몸무게를 입력받는다
    RadioGroup inGender; // 성별 선택
    ConstraintLayout dataLayer;
    Button inputBtn;
    int touched = 0; //터치횟수
    int gender = 3;

    public String u_email;
    public String u_passwd;
    public String u_nickname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.welcomepage);

        mFirebaseAuth = FirebaseAuth.getInstance();
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");

        welcomeText = findViewById(R.id.welcomeTextFirst);
        inHeight = findViewById(R.id.inputHeight);
        inWeight = findViewById(R.id.inputWeight);
        inGender = findViewById(R.id.inputGender);
        dataLayer = findViewById(R.id.dataInputLayout);
        inputBtn = findViewById(R.id.infoInputButton);

        dataLayer.setAlpha(0.0f);

        //첫번째 텍스트를 클릭 시 애니메이션 작동
        welcomeText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                welcomeText.animate().alpha(0.0f).setDuration(1000);
                Handler handler = new Handler(); //애니메이션에 딜레이를 넣어주는 핸들러
                if (touched == 0) { //첫 터치 시
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            welcomeText.setText("회원님의\n건강관리를 위해");
                            welcomeText.animate().alpha(1.0f).setDuration(1000);
                        }
                    }, 1000);
                    touched = 1;
                } else if (touched == 1) { //두번째 터치 시
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            welcomeText.setText("데이터를\n입력받겠습니다.");
                            welcomeText.animate().alpha(1.0f).setDuration(1000);
                        }
                    }, 1000);
                    touched = 2;
                } else { //세번째 터치 시 데이터 입력
                    welcomeText.setEnabled(false); //환영문구 비활성화
                    handler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            dataLayer.animate().alpha(1.0f).setDuration(1000); //데이터입력 뷰 활성화
                        }
                    }, 1000);
                    inHeight.setEnabled(true);
                    inWeight.setEnabled(true);
                    inGender.setEnabled(true);
                    inputBtn.setEnabled(true);
                }
            }
        });
        inGender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.male) {
                    gender = 0;
                    Toast.makeText(getApplicationContext(), "남성", Toast.LENGTH_SHORT).show();
                } else if (checkedId == R.id.female) {
                    gender = 1;
                    Toast.makeText(getApplicationContext(), "여성", Toast.LENGTH_SHORT).show();
                }
            }
        });
        inputBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (gender==3) {
                    Toast.makeText(getApplicationContext(), "성별을 선택하세요", Toast.LENGTH_SHORT).show();
                }
                else {
                    if (SignUp.signupCheck) {
                        u_email = SignUp.userEmail;
                        u_passwd = SignUp.userPW;
                        u_nickname = SignUp.userNickname;

                    } else {
                        u_email = MainActivity.email;
                        u_passwd = MainActivity.pw;
                        u_nickname = MainActivity.nickname + "_K";
                    }
                    Log.e("check", "왜안돼:  " + u_email + " " + u_passwd + " " + u_nickname + " ");

                    String u_gender="?";
                    if(gender==1) {
                        u_gender = "남성";
                    }else {
                       u_gender = "여성";
                    }
                    String u_heightStr = inHeight.getText().toString();
                    Float u_height = Float.parseFloat(u_heightStr);

                    String u_weightStr = inHeight.getText().toString();
                    Float u_weight = Float.parseFloat(u_weightStr);

                    String finalU_gender = u_gender;
                    mFirebaseAuth.createUserWithEmailAndPassword(u_email, u_passwd).addOnCompleteListener(welcome.this, new OnCompleteListener<AuthResult>() {

                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                FirebaseUser user = mFirebaseAuth.getCurrentUser();

                                UserAccount account = new UserAccount();
                                account.setIdToken(user.getUid());
                                account.setEmail(user.getEmail());
                                account.setPassword(u_passwd);
                                account.setNickname(u_nickname);
                                account.setProfileImage(null);
                                account.setGender(finalU_gender);
                                account.setHeight(u_height);

                                UserPhysicalInfo physicalInfo = new UserPhysicalInfo();
                                physicalInfo.setWeight(u_weight);
                                //physicalInfo.setFatMass(Float.valueOf(0));
                                //physicalInfo.setMuscleMass(Float.valueOf(0));
                                //physicalInfo.setTheDate(LocalDate.now());
                                //physicalInfo.setEmail(user.getEmail());

                                UserNicknameList nickList = new UserNicknameList();
                                nickList.setNickname(u_nickname);

                                // setValue : db에 insert
                                mDatabaseRef.child("UserAccount").child(u_nickname).setValue(account);
                                mDatabaseRef.child("UserNicknameList").child(u_nickname).setValue(nickList);
                                mDatabaseRef.child("UserAccount").child(u_nickname).child("UserPhysicalInfo").child(LocalDate.now().toString()).setValue(physicalInfo);

                                StorageReference ppRef = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child("ProfileImage").child(u_nickname);


                                LinearLayout linearLayout = new LinearLayout(welcome.this);
                                linearLayout.setOrientation(LinearLayout.VERTICAL);
                                ImageView imageView = new ImageView(welcome.this);
                                imageView.setImageResource(R.drawable.profile_image);
                                BitmapDrawable bitmapDrawable = (BitmapDrawable) imageView.getDrawable();
                                Bitmap bitmap = bitmapDrawable.getBitmap();

                                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                                bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);
                                byte[] data = baos.toByteArray();

                                UploadTask uploadTask = ppRef.putBytes(data);

                                uploadTask.addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                                    @Override
                                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                                        AlertDialog.Builder bulider = new AlertDialog.Builder(welcome.this);
                                        AlertDialog dialog1 = bulider.setMessage("회원가입 되었습니다.").setNegativeButton("확인", new DialogInterface.OnClickListener() {
                                            @Override
                                            public void onClick(DialogInterface dialog1, int which) {
                                                Intent intent = new Intent(welcome.this, MainActivity.class);
                                                startActivity(intent);
                                            }
                                        }).create();
                                        dialog1.show();
                                    }
                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {

                                    }
                                });


//                            AlertDialog.Builder bulider = new AlertDialog.Builder(welcome.this);
//                            AlertDialog dialog1 = bulider.setMessage("회원가입 되었습니다.").setNegativeButton("확인", new DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick(DialogInterface dialog1, int which) {
//                                    Intent intent = new Intent(welcome.this, MainActivity.class);
//                                    startActivity(intent);
//                                }
//                            }).create();
//                            dialog1.show();
                            } else {
                                Toast.makeText(welcome.this, "회원가입에 실패했습니다.", Toast.LENGTH_LONG).show();
                            }
                        }
                    });
                }
            }
        });
    }

}

