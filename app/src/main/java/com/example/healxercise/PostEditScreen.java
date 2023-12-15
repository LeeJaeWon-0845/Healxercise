package com.example.healxercise;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import org.checkerframework.checker.units.qual.A;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

public class PostEditScreen extends AppCompatActivity {

    EditText postTitle, postDetail;
    Button galleryBtn, uploadBtn;
    ImageView uploadImage;
    Uri uri2;
    byte[] byteArray;
    String postNum, postingTitle, postingDetail;
    Bitmap bitmap;
    String postDate, postHour, postMinute, post_nickname;
    ImageButton exit;

    String nickname, title, detail, theDate, theHour, postId, theMinute;
    boolean change=false;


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
        Intent intent = getIntent();

        postId = intent.getStringExtra("postId");
        post_nickname = intent.getStringExtra("nickname");
        DatabaseReference ref1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(post_nickname).child("Post").child(postId);
        StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child(post_nickname).child("Post").child(postId);


        ref1.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                nickname = snapshot.child("nickname").getValue(String.class);
                title = snapshot.child("postTitle").getValue(String.class);
                detail = snapshot.child("postDetail").getValue(String.class);
                theDate = snapshot.child("postDate").getValue(String.class);
                theHour = snapshot.child("postHour").getValue(String.class);
                theMinute  = snapshot.child("postMinute").getValue(String.class);

                postTitle.setText(title);
                postDetail.setText(detail);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        ref2.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(getApplicationContext()).load(uri).diskCacheStrategy(DiskCacheStrategy.ALL).into(uploadImage);
                uri2=uri;
            }

        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
               // Toast.makeText(getApplicationContext(), "이미지로드실패", Toast.LENGTH_SHORT).show();
            }
        });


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

                postingTitle =postTitle.getText().toString();
                postingDetail = postDetail.getText().toString();

                if(postingTitle.length() != 0 && postingDetail.length()!=0){
                    //DatabaseReference ref1= FirebaseDatabase.getInstance().getReference("Healxercise").child("Post").child(postId);
                    //StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("Post").child(postId);

                    if(change)
                    {
                        ref2.delete();
                        UploadTask uploadTask = ref2.putFile(uri2);

                        uploadTask.addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                                Map<String, Object> updat = new HashMap<>();
                                updat.put("postTitle",postingTitle);
                                updat.put("postDetail",postingDetail);
                                ref1.updateChildren(updat);
                                finish();
                            }
                        });
                    }
                    else
                    {
                        Map<String, Object> updat = new HashMap<>();
                        updat.put("postTitle",postingTitle);
                        updat.put("postDetail",postingDetail);

                        ref1.updateChildren(updat);
                        finish();
                    }
                }
                else
                    Toast.makeText(getApplicationContext(),"제목과 내용을 입력해주세요", Toast.LENGTH_SHORT).show();
            }
        });

    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch(requestCode) {
            case 1:
                if (resultCode == RESULT_OK)
                {
                    uri2 = data.getData();
                    change = true;
                    uploadImage.setImageURI(uri2);
                }
                break;
        }
    }
}
