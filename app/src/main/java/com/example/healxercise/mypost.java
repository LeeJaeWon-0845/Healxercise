package com.example.healxercise;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Comparator;

public class mypost extends AppCompatActivity {
    public PostingListAdapter adapter;
    DatabaseReference myPostRef;
    String postArray[][];
    int k;
    ListView listView;

    @Override
    protected void onResume() {
        super.onResume();
        myPostRef = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(HomeFragment.nickname).child("Post");
        postArray = new String[100][7];
        adapter = new PostingListAdapter();
        listView = findViewById(R.id.mypost);
        k=0;

        myPostRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                adapter = new PostingListAdapter();
                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    String postId = postSnapshot.getKey();
                    DatabaseReference postInfoRef = myPostRef.child(postId);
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
                                postArray[k][6] = HomeFragment.nickname;

                                adapter.addItem(new PostingListItem(postArray[k][0], postArray[k][1], postArray[k][2], postArray[k][3], postArray[k][4], postArray[k][5], postArray[k][6]));
                                listView.setAdapter(adapter);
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

    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.mypost);


        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);

        title.setText("내 게시물 보기");



//        adapter.addItem(new PostingListItem("바나나 헬스장에서 같이 운동하실분.","내일 7시에 갈 예정인데 혹시 나랑같이 운동할사람 있나 등할거임","10/09 12:21",R.drawable.gym_health));
//        adapter.addItem(new PostingListItem("오늘 저녁 7시에 한강 뛸사람~!","ㅈㄱㄴ","10/09 09:50",R.drawable.river));
//        adapter.addItem(new PostingListItem("프로틴 요즘 뭐가 좋나요?","운동은 하고 있고 일반식 먹고있는데 근육이 잘안붙는거 같아서요 추천할만한거 있나요?","10/08 22:35",R.drawable.protein));

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
//    class PostingListAdapter extends BaseAdapter {
//        ArrayList<PostingListItem> items = new ArrayList<PostingListItem>();
//        Context context;
//
//        @Override
//        public int getCount() {
//            return items.size();
//        }
//
//        @Override
//        public Object getItem(int position) {
//            return items.get(position);
//        }
//
//        @Override
//        public long getItemId(int position) {
//            return position;
//        }
//
//        @Override
//        public View getView(int position, View convertView, ViewGroup parent) {
//            context = parent.getContext();
//            PostingListItem postingListItem = items.get(position);
//
//            if(convertView == null) {
//                LayoutInflater inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//                convertView = inflater.inflate(R.layout.posting_list, parent, false);
//            }
//
//            TextView postingTitle = convertView.findViewById(R.id.postingTitle);
//            TextView postingContent= convertView.findViewById(R.id.postingContent);
//            TextView postingDate= convertView.findViewById(R.id.postingDate);
//            ImageView postingImage = convertView.findViewById(R.id.postingImage);
//            LinearLayout linearLayout = convertView.findViewById(R.id.postingLayout);
//
////            postingTitle.setText(postingListItem.getPostingTitle());
////            postingContent.setText(postingListItem.getPostingContent());
////            postingDate.setText(postingListItem.getPostingDate());
////            postingImage.setImageResource(postingListItem.getPostingImage());
//
//            linearLayout.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    Intent intent = new Intent(context, Post.class);
//                    context.startActivity(intent);
//
//                }
//            });
//
//            return convertView; //convertView View 객체를 리턴합니다.
//        }
//
//        public void addItem(PostingListItem item) {
//            items.add(item);
//        }
//
//    }
}
