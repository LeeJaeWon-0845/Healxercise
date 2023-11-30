package com.example.healxercise;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentContainerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.Firebase;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import de.hdodenhof.circleimageview.CircleImageView;

public class PostScreen extends AppCompatActivity {
    DeepFineIndicator indicator = new DeepFineIndicator();
    EditText postTitle, postDetail;
    Button galleryBtn, uploadBtn;
    ImageButton exit;
    ImageView uploadImage;
    Uri uri;
    byte[] byteArray;
    int i = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.postingscreen);
        postTitle = findViewById(R.id.postTitle);
        postDetail = findViewById(R.id.postDetail);

        galleryBtn = findViewById(R.id.galleryBtn);
        uploadBtn = findViewById(R.id.uploadBtn);
        uploadImage = findViewById(R.id.uploadImage);
        exit = findViewById(R.id.toolbar_exit);
        galleryBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent, 1);
            }
        });

        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });




        uploadBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                indicator.showDialog(PostScreen.this);
                String title = postTitle.getText().toString();
                String detail = postDetail.getText().toString();


                //=============================================================================
                String nickname = HomeFragment.nickname;


                //MainPage.nickname, MainPage.email
                //=============================================================================

                long now = System.currentTimeMillis();
                Date date = new Date(now);
                SimpleDateFormat theDate = new SimpleDateFormat("yyyy-MM-dd");
                SimpleDateFormat theHour = new SimpleDateFormat("hh");
                SimpleDateFormat theMinute = new SimpleDateFormat("mm");
                String postDate = theDate.format(date);
                String postHour = theHour.format(date);
                String postMinute = theMinute.format(date);


                if(title.length() != 0 && detail.length()!=0 && i==1){

                    DatabaseReference ref1= FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(nickname).child("Post");


                    String postId = ref1.push().getKey();
                    StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child(nickname).child("Post").child(postId);
                    UploadTask uploadTask = ref2.putFile(uri);
                    uploadTask.addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                        @Override
                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                            Log.d("성공~","했다 ㅋㅋ");
                            PostClass postClass = new PostClass(title, detail, postDate, postHour, postMinute, postId);
                            ref1.child(postId).setValue(postClass);
                            finish();
                            indicator.hideLoading();
                        }
                    });
                    //PostClass postClass = new PostClass(title, detail, postDate, postHour, postMinute, postId);
                    // ref1.child(postId).setValue(postClass);

                }
                else {
                    Toast.makeText(getApplicationContext(), "제목, 내용, 사진을 입력해주세요", Toast.LENGTH_SHORT).show();
                    indicator.hideLoading();
                }
            }
        });
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        switch(requestCode) {
            case 1:
                if (resultCode == RESULT_OK) {
                    uri = data.getData();
                    uploadImage.setImageURI(uri);
                    i=1;
                }
                break;
        }
    }
}
