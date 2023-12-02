package com.example.healxercise;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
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
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.imgchange);
        circleImg = (CircleImageView) findViewById(R.id.Imguser);
        GridView gv = (GridView) findViewById(R.id.gView);
        GAdapter gAdapter = new GAdapter(this);
        gv.setAdapter(gAdapter);

        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);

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
                }
                break;
        }
    }
    class GAdapter extends BaseAdapter {
        Context context;
        Integer[] imgID;

        de.hdodenhof.circleimageview.CircleImageView circleImg = (CircleImageView) findViewById(R.id.Imguser);
        Button pimgchange = (Button) findViewById(R.id.pimgchange);

        public GAdapter(Context context) {
            this.context = context;
            imgID = imgchange.imgID;
        }

        @Override
        public int getCount() {
            return imgID.length;
        }

        @Override
        public Object getItem(int position) {
            return null;
        }

        @Override
        public long getItemId(int position) {
            return 0;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ImageView iVG = new ImageView(context);
            iVG.setLayoutParams(new ViewGroup.LayoutParams(250, 250));
            iVG.setScaleType(ImageView.ScaleType.FIT_CENTER);
            iVG.setPadding(5, 30, 5, 30);

            iVG.setImageResource(imgID[position]);

            if(position == 6){
                iVG.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        circleImg.setImageResource(imgID[position]);
                    }
                });
            }else{
                iVG.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(Intent.ACTION_PICK);
                        intent.setType("image/*");
                        startActivityForResult(intent, 1);
                    }
                });
            }

            pimgchange.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    AlertDialog.Builder dlg = new AlertDialog.Builder(imgchange.this);
                    dlg.setTitle("프로필 이미지 변경");
                    dlg.setMessage("프로필 이미지를 수정하시겠습니까?");
                    dlg.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child("ProfileImage").child(HomeFragment.nickname);

                            UploadTask uploadTask = ref2.putFile(uri);
                            uploadTask.addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                                @Override
                                public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                                    Log.d("성공~","했다 ㅋㅋ");
                                    finish();
                                }
                            });

                            //finish();
                        }
                    });
                    dlg.setNegativeButton("취소",null);
                    dlg.show();
                }
            });
            return iVG;
        }


    }
}

