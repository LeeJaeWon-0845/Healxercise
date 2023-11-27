package com.example.healxercise;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class namechange extends AppCompatActivity {
    private DatabaseReference mDatabaseRef;
    private FirebaseAuth auth;
    int check = 3;

    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.namechange);

        auth = FirebaseAuth.getInstance();

        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");

        Button doublecheck = (Button) findViewById(R.id.doublecheck);
        Button change = (Button) findViewById(R.id.change);

        EditText newname = findViewById(R.id.newname);

        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);

        title.setText("닉네임 변경");

        doublecheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SignUp.userNickname = newname.getText().toString();

                if (SignUp.userNickname.equals("")) {
                    Toast toast = Toast.makeText(namechange.this, "닉네임을 입력하세요", Toast.LENGTH_LONG);
                    toast.show();
                } else {
                    mDatabaseRef.child("UserAccount").child(newname.getText().toString()).child("nickname").addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            String value = snapshot.getValue(String.class);
                            if (value != null) {
                                Toast.makeText(getApplicationContext(), "사용중인 닉네임입니다.", Toast.LENGTH_SHORT).show();//토스메세지 출력
                                check = 1;
                            } else {
                                Toast toast = Toast.makeText(namechange.this, "사용가능한 닉네임입니다", Toast.LENGTH_LONG);
                                toast.show();
                                check = 0;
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


        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (newname.getText().toString() == null || newname.getText().toString().equals("")) {
                    Toast.makeText(namechange.this, "닉네임을 입력해주세요", Toast.LENGTH_SHORT).show();
                } else if (check == 1 || check == 3) {
                    Toast.makeText(namechange.this, "닉네임 중복 검사를 해주세요", Toast.LENGTH_SHORT).show();
                } else {
                    AlertDialog.Builder dlg = new AlertDialog.Builder(namechange.this);
                    dlg.setMessage("닉네임을 수정하시겠습니까?");
                    dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            FirebaseUser user = auth.getCurrentUser();
                            String newNickname = newname.getText().toString();

                            UserProfileChangeRequest nicknameupdates = new UserProfileChangeRequest.Builder().setDisplayName(newNickname).build();

                            if (user != null) {
                                user.updateProfile(nicknameupdates).addOnCompleteListener(new OnCompleteListener<Void>() {
                                    @Override
                                    public void onComplete(@NonNull Task<Void> task) {
                                        Log.d("Debug", "Firebase 작업 완료");
                                        if (task.isSuccessful()) {
                                            Toast.makeText(getApplicationContext(), newNickname + "닉네임이 변경되었습니다.", Toast.LENGTH_SHORT).show();
                                        } else {
                                            Toast.makeText(getApplicationContext(), "닉네임이 변경에 실패했습니다.", Toast.LENGTH_SHORT).show();
                                        }
                                    }
                                });
                            }
                                //mDatabaseRef.child("UserAccount").child(currentNickname).child("nickname").setValue(newNickname);
                                finish();
                        }
                    });
                    dlg.setNegativeButton("취소", null);
                    dlg.show();
                }
            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
