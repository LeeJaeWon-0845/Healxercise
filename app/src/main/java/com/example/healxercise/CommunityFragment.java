package com.example.healxercise;

import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.squareup.picasso.Picasso;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;

public class CommunityFragment extends Fragment {

    private AppCompatActivity cm;
    //커뮤니티 게시글 목록 어댑터
    public PostingListAdapter adapter;

    //광고 이미지 어댑터
    ViewPager2 adView;
    ItemAdapter itemAdapter;
    int[] images = {R.drawable.communityad, R.drawable.communityad, R.drawable.communityad, R.drawable.communityad};
    FloatingActionButton postingBtn;
    ListView list;
    int k;
    String postArray[][];


    public void onAttach(Context context) {
        super.onAttach(context);
        // cm = (AppCompatActivity) context;
    }

    public void onResume() {
        super.onResume();
        // cm.setTitle("커뮤니티");
        adapter = new PostingListAdapter();

        DatabaseReference ref_1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount");
        //유저 정보 받아오는걸 위한 경로

        ref_1.addListenerForSingleValueEvent(new ValueEventListener() { //
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                k = 0;
                for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                    String postNickname = userSnapshot.getKey(); // 유저 닉네임을 받아옴
                    DatabaseReference userPostRef = ref_1.child(postNickname).child("Post");
                    postArray = new String[100][7];
                    adapter = new PostingListAdapter();
                    userPostRef.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                                String postId = postSnapshot.getKey();
                                DatabaseReference postInfoRef = userPostRef.child(postId);
                                postInfoRef.addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        if (snapshot.exists()) {
                                            postArray[k][0] = snapshot.child("postId").getValue(String.class);
                                            postArray[k][1] = snapshot.child("postTitle").getValue(String.class);
                                            postArray[k][2] = snapshot.child("postDetail").getValue(String.class);
                                            postArray[k][3] = snapshot.child("postDate").getValue(String.class);
                                            postArray[k][4] = snapshot.child("postHour").getValue(String.class);
                                            postArray[k][5] = snapshot.child("postMinute").getValue(String.class);
                                            postArray[k][6] = postNickname;

                                            adapter.addItem(new PostingListItem(postArray[k][0], postArray[k][1], postArray[k][2], postArray[k][3], postArray[k][4], postArray[k][5], postArray[k][6]));
                                            list.setAdapter(adapter);
                                        }
                                    }

                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {

                                    }
                                });
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
                adapter = new PostingListAdapter();
                // postArray정렬필요==========================================================================================================
            }


            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_community, container, false);

        adView = view.findViewById(R.id.communityAdViewPager);
        itemAdapter = new ItemAdapter(images);

        adView.setAdapter(itemAdapter);
        TextView title = view.findViewById(R.id.toolbar_title);
        title.setText("게시판");

        list = view.findViewById(R.id.listView);

        postingBtn = view.findViewById(R.id.postingBtn);
        postingBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), PostScreen.class);
                getActivity().startActivity(intent);
            }
        });


        return view;
    }
}


class PostingListAdapter extends BaseAdapter {
    ArrayList<PostingListItem> items = new ArrayList<PostingListItem>();
    Context context;

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        context = parent.getContext();
        PostingListItem postingListItem = items.get(position);

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        convertView = inflater.inflate(R.layout.posting_list, parent, false);

        TextView postingTitle = convertView.findViewById(R.id.postingTitle);
        TextView postingContent = convertView.findViewById(R.id.postingContent);
        TextView postingDate = convertView.findViewById(R.id.postingDate);
        ImageView postingImage = convertView.findViewById(R.id.postingImage);
        LinearLayout linearLayout = convertView.findViewById(R.id.postingLayout);


        postingTitle.setText(postingListItem.getPostTitle());
        postingContent.setText(postingListItem.getPostDetail());
        postingDate.setText(postingListItem.getPostDate() + " " + postingListItem.getPostHour() + ":" + postingListItem.getPostMinute());

        StorageReference postImage = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child(postingListItem.getPostNickname()).child("Post").child(postingListItem.getPostId());

        postImage.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Picasso.get().load(uri).into(postingImage);
                //Bitmap bitmap = BitmapFactory.decodeStream()
                //Glide.with(context).load(uri).diskCacheStrategy(DiskCacheStrategy.ALL).into(postingImage);
            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                //Toast.makeText(context, "이미지로드실패", Toast.LENGTH_SHORT).show();
            }
        });

        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, Post.class);
                intent.putExtra("postId", postingListItem.getPostId());
                context.startActivity(intent);

            }
        });

        return convertView; //convertView View 객체를 리턴합니다.
    }

    public void addItem(PostingListItem item) {
        items.add(item);
        items.sort(new Comparator<PostingListItem>() {
            @Override
            public int compare(PostingListItem postingListItem, PostingListItem t1) {
                return postingListItem.getDate().before(t1.getDate()) ? 0 : -1;
            }
        });
    }

}

class PostingListItem {
    private String postTitle;
    private String postDate; // yyyy-MM-dd

    private String postDetail;
    private String postHour;
    private String postMinute;
    private String postId;
    private String postNickname;
    //아이디 타이틀 데이트 시 분 닉


    public Date getDate() {
        String strDate = getPostDate();
        String[] splittedDate = strDate.split("-");
        int hour = Integer.parseInt(getPostHour());
        int minute = Integer.parseInt(getPostMinute());
        Date date = new Date(
                Integer.parseInt(splittedDate[0]),
                Integer.parseInt(splittedDate[1]),
                Integer.parseInt(splittedDate[2]),
                hour,
                minute
        );

        return date;
    }

    public String getPostId() {
        return postId;
    }

    public void setPostId() {
        this.postId = postId;
    }

    public String getPostTitle() {
        return postTitle;
    }

    public void setPostTitle(String postTitle) {
        this.postTitle = postTitle;
    }

    public String getPostDetail() {
        return postDetail;
    }

    public void setPostDetail(String postDetail) {
        this.postDetail = postDetail;
    }

    public String getPostDate() {
        return postDate;
    }

    public void setPostDate(String postDate) {
        this.postDate = postDate;
    }

    public String getPostHour() {
        return postHour;
    }

    public void setPostHour(String postHour) {
        this.postHour = postHour;
    }

    public String getPostMinute() {
        return postMinute;
    }

    public void setPostMinute() {
        this.postMinute = postMinute;
    }

    public String getPostNickname() {
        return postNickname;
    }

    public void setPostNickname(String postNickname) {
        this.postNickname = postNickname;
    }


    PostingListItem(String postId, String postTitle, String postDetail, String postDate, String postHour, String postMinute, String postNickname) {
        this.postId = postId;
        this.postTitle = postTitle;
        this.postDetail = postDetail;
        this.postDate = postDate;
        this.postHour = postHour;
        this.postMinute = postMinute;
        this.postNickname = postNickname;
    }
}