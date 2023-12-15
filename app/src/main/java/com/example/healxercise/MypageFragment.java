package com.example.healxercise;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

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
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import org.w3c.dom.Text;

public class MypageFragment extends Fragment {
    private FirebaseAuth mFirebaseAuth;
    ImageView pp;

    public void onAttach(Context context) {
        super.onAttach(context);
    }
    public void onResume() {
        super.onResume();
        StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child("ProfileImage").child(HomeFragment.nickname);

        ref2.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(getContext()).load(uri).diskCacheStrategy(DiskCacheStrategy.ALL).into(pp);
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
              //  Toast.makeText(getContext(), "이미지로드실패", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_mypage, container, false);

        pp = view.findViewById(R.id.pp);
        LinearLayout mychall = view.findViewById(R.id.mychall);
        LinearLayout mymatching = view.findViewById(R.id.mymatching);
        LinearLayout mypost = view.findViewById(R.id.mypost);
        LinearLayout mynickname = view.findViewById(R.id.namechange);
        LinearLayout myimg = view.findViewById(R.id.myimg);
        LinearLayout password = view.findViewById(R.id.password);
        TextView btnlogout = view.findViewById(R.id.btnlogout);
        TextView nickname = view.findViewById(R.id.nickname);
        TextView sucess_count = view.findViewById(R.id.sucess_chall_count_TV);
        mFirebaseAuth = FirebaseAuth.getInstance();

        nickname.setText(HomeFragment.nickname+" 님");
        sucess_count.setText(HomeFragment.sucess_chall_count+"");

        TextView title = view.findViewById(R.id.toolbar_title);
        title.setText("마이페이지");



        mychall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),mychallenge.class);
                startActivity(intent);
            }
        });
        mymatching.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),mymatching.class);
                startActivity(intent);
            }
        });
        mypost.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),mypost.class);
                startActivity(intent);
            }
        });
        mynickname.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),namechange.class);
                startActivity(intent);
            }
        });
        myimg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),imgchange.class);
                startActivity(intent);
            }
        });
        password.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent (getContext(),passwdchange.class);
                startActivity(intent);
            }
        });
        btnlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder dlg = new AlertDialog.Builder(getContext());
                dlg.setTitle("로그아웃");
                dlg.setMessage("로그아웃하시겠습니까?");
                dlg.setPositiveButton("확인",new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // 확인 버튼이 클릭되었을 때 처리할 코드를 여기에 작성합니다.
                        mFirebaseAuth.signOut();
                        Intent intent = new Intent(getContext(),MainActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(intent);
                    }
                });
                dlg.setNegativeButton("취소",null);
                dlg.show();
            }
        });
        return view;
    }
}
