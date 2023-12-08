package com.example.healxercise;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class passwdchange extends AppCompatActivity {
    public EditText email, mCode;
    int random;

    private DatabaseReference mDatabaseRef; //실시간

    private FirebaseAuth mFirebaseAuth;
    FirebaseAuth auth = FirebaseAuth.getInstance();
    FirebaseUser user = auth.getCurrentUser();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.passwdchange);

        Button codesend = (Button) findViewById(R.id.codesend);
        Button verify = (Button) findViewById(R.id.verify);
        Button passwdchange = (Button) findViewById(R.id.passwdchange);
        Button btnReturn = (Button) findViewById(R.id.btnReturn);
        EditText passwd = (EditText) findViewById(R.id.passwd);
        EditText passwdcheck = (EditText) findViewById(R.id.passwdcheck);
        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);

        email = (EditText) findViewById(R.id.email);
        mCode = (EditText) findViewById(R.id.verifycode);

        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Healxercise");
        DatabaseReference valueRef = mDatabaseRef.child("UserAccount").child(HomeFragment.nickname).child("password");

        title.setText("비밀번호 변경");

        codesend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (email.getText().toString() == null || email.getText().toString().equals("")) {
                    Toast toast = Toast.makeText(passwdchange.this, "이메일을 입력해주세요", Toast.LENGTH_SHORT);
                    toast.show();
                } else {
                    if (user.getEmail().equals(email.getText().toString().trim())) {
                        sendMail();
                        Toast toast = Toast.makeText(passwdchange.this, "인증번호를 발송하였습니다", Toast.LENGTH_SHORT);
                        toast.show();
                    } else {
                        Toast toast = Toast.makeText(passwdchange.this, "현재 로그인된 이메일 계정이 아닙니다.", Toast.LENGTH_SHORT);
                        toast.show();
                    }
                }
            }
        });

        verify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String code = mCode.getText().toString().trim();

                if (code.equals(String.valueOf(random))) {
                    Toast toast = Toast.makeText(passwdchange.this, "인증되었습니다", Toast.LENGTH_SHORT);
                    toast.show();
                    verify.setEnabled(false);
                    codesend.setEnabled(false);
                    email.setEnabled(false);
                    mCode.setEnabled(false);
                    passwdchange.setEnabled(true);

                } else {
                    Toast toast = Toast.makeText(passwdchange.this, "잘못된 인증번호입니다.", Toast.LENGTH_SHORT);
                    toast.show();
                    verify.setEnabled(true);
                    codesend.setEnabled(true);
                    email.setEnabled(true);
                    mCode.setEnabled(true);
                }
            }
        });

        passwdchange.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (passwd.getText().toString() == null || passwd.getText().toString().equals("") ||
                        passwdcheck.getText().toString() == null || passwdcheck.getText().toString().equals("")) {
                    Toast.makeText(passwdchange.this, "비밀번호를 입력해주세요", Toast.LENGTH_SHORT).show();
                } else if (passwd.getText().toString().length()<6 || passwdcheck.getText().toString().length()<6) {
                    Toast.makeText(passwdchange.this, "비밀번호를 6자리 이상 입력해주세요.", Toast.LENGTH_SHORT).show();
                } else {
                    if (passwd.getText().toString().equals(passwdcheck.getText().toString())) {
                        AlertDialog.Builder dlg = new AlertDialog.Builder(passwdchange.this);
                        dlg.setTitle("비밀번호 변겅");
                        dlg.setMessage("비밀번호를 수정하시겠습니까?");
                        dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                updatePassword(passwd.getText().toString());
                                valueRef.setValue(passwd.getText().toString());
                                finish();
                            }
                        });
                        dlg.setNegativeButton("취소", null);
                        dlg.show();
                    } else {
                        Toast.makeText(passwdchange.this, "비밀번호가 일치하지 않습니다", Toast.LENGTH_SHORT).show();
                    }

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

    private void sendMail() {

        String mail = email.getText().toString().trim();
        String subject = "Healxercise 비밀번호 변경 인증번호 알림";


        int min = 10000;
        int max = 99999;
        random = (int) ((Math.random() * (max - min)) + min);

        String message = "비밀번호 변경 인증번호 : " + random;

        //Send Mail
        JavaMailAPI javaMailAPI = new JavaMailAPI(this, mail, subject, message);

        javaMailAPI.execute();
    }

    private void updatePassword(String newPassword) {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        if (user != null) {
            user.updatePassword(newPassword)
                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(Task<Void> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(passwdchange.this, "비밀번호가 수정되었습니다.", Toast.LENGTH_SHORT).show();

                            }
                        }
                    });
        }
    }
}