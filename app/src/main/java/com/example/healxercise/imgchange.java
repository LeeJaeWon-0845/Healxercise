package com.example.healxercise;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.ByteArrayOutputStream;

import de.hdodenhof.circleimageview.CircleImageView;

public class imgchange extends AppCompatActivity {

    public static Integer[] imgID = {R.drawable.profile_image1, R.drawable.profile_image2, R.drawable.profile_image3, R.drawable.profile_image4, R.drawable.profile_image5, R.drawable.add};
    de.hdodenhof.circleimageview.CircleImageView circleImg;
    Button changeBtn;
    byte[] data;
    de.hdodenhof.circleimageview.CircleImageView pp1,pp2,pp3,pp4,pp5,plus;

    int i=0;

    public void onResume() {
        super.onResume();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.imgchange);
        circleImg = (CircleImageView) findViewById(R.id.Imguser);
        StorageReference ppRef = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child("ProfileImage").child(HomeFragment.nickname);
        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);
        pp1=(CircleImageView) findViewById(R.id.pp1);
        pp2=(CircleImageView) findViewById(R.id.pp2);
        pp3=(CircleImageView) findViewById(R.id.pp3);
        pp4=(CircleImageView) findViewById(R.id.pp4);
        pp5=(CircleImageView) findViewById(R.id.pp5);
        plus = (CircleImageView) findViewById(R.id.plus);
        changeBtn = findViewById(R.id.pimgchange);


        StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child("ProfileImage").child(HomeFragment.nickname);

        ref2.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(getApplicationContext()).load(uri).diskCacheStrategy(DiskCacheStrategy.ALL).into(circleImg);
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
               // Toast.makeText(getApplicationContext(), "이미지로드실패", Toast.LENGTH_SHORT).show();
            }
        });

        changeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(imgchange.this);
                dlg.setTitle("프로필 이미지 변경");
                dlg.setMessage("프로필 이미지를 수정하시겠습니까?");
                dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child("ProfileImage").child(HomeFragment.nickname);

                        if(i==1)
                        {
                            UploadTask uploadTask = ref2.putFile(uri);
                            uploadTask.addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                                @Override
                                public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                                    Log.d("성공~","했다 ㅋㅋ");
                                    finish();
                                }
                            });
                        }else if (i==2)
                        {
                            UploadTask uploadTask= ppRef.putBytes(data);
                            uploadTask.addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                                @Override
                                public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                                    finish();
                                }
                            });
                        }
                    }
                });

                dlg.setNegativeButton("취소",null);
                dlg.show();
            }
        });

        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, 1);
            }
        });

        pp1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                circleImg.setImageResource(R.drawable.profile_image1);
                i=2;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) circleImg.getDrawable();
                Bitmap bitmap = bitmapDrawable.getBitmap();

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100,baos);
                data = baos.toByteArray();
            }
        });

        pp2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                circleImg.setImageResource(R.drawable.profile_image2);
                i=2;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) circleImg.getDrawable();
                Bitmap bitmap = bitmapDrawable.getBitmap();

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100,baos);
                data = baos.toByteArray();
            }
        });

        pp3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                circleImg.setImageResource(R.drawable.profile_image3);
                i=2;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) circleImg.getDrawable();
                Bitmap bitmap = bitmapDrawable.getBitmap();

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100,baos);
                data = baos.toByteArray();
            }
        });

        pp4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                circleImg.setImageResource(R.drawable.profile_image4);
                i=2;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) circleImg.getDrawable();
                Bitmap bitmap = bitmapDrawable.getBitmap();

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100,baos);
                data = baos.toByteArray();
            }
        });
        pp5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                circleImg.setImageResource(R.drawable.profile_image5);
                i=2;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) circleImg.getDrawable();
                Bitmap bitmap = bitmapDrawable.getBitmap();

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 100,baos);
                data = baos.toByteArray();
            }
        });

        title.setText("프로필 이미지 변경");

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    Uri uri;

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch(requestCode) {
            case 1:
                if (resultCode == RESULT_OK) {
                    uri = data.getData();
                    circleImg.setImageURI(uri);
                    i=1;
                }
                break;
        }

    }
}

