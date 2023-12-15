package com.example.healxercise;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import org.json.JSONArray;
import org.json.JSONObject;


import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class Post extends AppCompatActivity {
    ImageView pp;
    boolean check = false;
    NestedScrollView sv;
    ImageView like;
    ImageView postImage, toolbar_post;
    TextView name, postTitle, postDetail, likeCount, commentCount, edit, delete,time;
    Button commentButton;
    Bitmap bitmap;
    RecyclerView commentList;
    EditText commentEditText;
    public static Context context;
    public CommentItemAdapter adapter;

    String commentCountAmount;
    int i = 0;         //좋아요를 누른건지 안누른건지   0 -> 좋아요안함   1->좋아요누름
    String [][] array;
    String [] array2;
    String commentDetail;
    String post_nickname;

    String postId;
    DatabaseReference ref1,ref2;
    int k;

    public void onResume() {
        super.onResume();

        Intent intent = getIntent();
        postId = intent.getStringExtra("postId") ;
        //연결하면 게시물아이디토큰예정
        //postId = "-NkEPPp_L4UX_pd4sg0e";
        DatabaseReference ref_1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount");
        //유저 정보 받아오는걸 위한 경로

        ref_1.addListenerForSingleValueEvent(new ValueEventListener() { //
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for(DataSnapshot userSnapshot : snapshot.getChildren())
                {
                    String postNickname = userSnapshot.getKey(); // 유저 닉네임을 받아옴
                    DatabaseReference userPostRef = ref_1.child(postNickname).child("Post").child(postId);
                    //받아온 유저닉네임으로 작성한 post중 postId와 일치하는것을 찾기 위한 경로
                    userPostRef.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists())
                            {
                                post_nickname = postNickname;
                                DatabaseReference postRef = ref_1.child(postNickname).child("Post").child(postId);
                                StorageReference postRef1 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child(postNickname).child("Post").child(postId);
                                postRef.addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        //String nickname = snapshot.child("nickname").getValue(String.class);
                                        String title = snapshot.child("postTitle").getValue(String.class);
                                        String detail = snapshot.child("postDetail").getValue(String.class);
                                        String theDate = snapshot.child("postDate").getValue(String.class);
                                        String theHour = snapshot.child("postHour").getValue(String.class);
                                        String theMinute  = snapshot.child("postMinute").getValue(String.class);

                                        postTitle.setText(title);
                                        postDetail.setText(detail);
                                        name.setText(postNickname+"님");
                                        time.setText(theDate+" "+theHour+":"+theMinute);

                                        if(postNickname.equals(HomeFragment.nickname))
                                        {
                                            edit.setVisibility(View.VISIBLE);
                                            delete.setVisibility(View.VISIBLE);
                                        }
                                        else
                                        {
                                            edit.setVisibility(View.GONE);
                                            delete.setVisibility(View.GONE);
                                        }

                                        StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child("ProfileImage").child(postNickname);

                                        ref2.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                            @Override
                                            public void onSuccess(Uri uri) {
                                                Glide.with(getApplicationContext()).load(uri).diskCacheStrategy(DiskCacheStrategy.ALL).into(pp);
                                            }
                                        }).addOnFailureListener(new OnFailureListener() {
                                            @Override
                                            public void onFailure(@NonNull Exception e) {
                                              //  Toast.makeText(getApplicationContext(), "이미지로드실패", Toast.LENGTH_SHORT).show();
                                            }
                                        });
                                    }

                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {

                                    }
                                });
                                postRef1.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                    @Override
                                    public void onSuccess(Uri uri) {
                                        Glide.with(context).load(uri).diskCacheStrategy(DiskCacheStrategy.ALL).into(postImage);
                                    }
                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                       // Toast.makeText(Post.this, "이미지로드실패", Toast.LENGTH_SHORT).show();
                                    }
                                });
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


    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.posting);
        context = this;

        pp=findViewById(R.id.pp);
        like = findViewById(R.id.like);
        postImage = findViewById(R.id.postImage);
        sv = findViewById(R.id.sv);

        name = findViewById(R.id.name);
        postTitle = findViewById(R.id.postTitle);
        postDetail = findViewById(R.id.postDetail);
        likeCount = findViewById(R.id.likeCount);
        commentCount = findViewById(R.id.commentCount);
        commentButton = findViewById(R.id.commentButton);
        commentList = findViewById(R.id.commentList);
        commentEditText = findViewById(R.id.commentEditText);
        edit = findViewById(R.id.edit);
        delete = findViewById(R.id.delete);
        toolbar_post = findViewById(R.id.toolbar_back_post);

        adapter = new CommentItemAdapter();

        time = findViewById(R.id.time);

        Intent intent = getIntent();


        commentList.setAdapter(adapter);


        intent = getIntent();
        postId = intent.getStringExtra("postId") ;
        //연결하면 게시물아이디토큰예정
        //postId = "-NkEPPp_L4UX_pd4sg0e";
        DatabaseReference ref_1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount");



        ref_1.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for(DataSnapshot userSnapshot : snapshot.getChildren())
                {
                    String postNickname = userSnapshot.getKey();
                    //Log.d("오긴옴",postNickname);

                    DatabaseReference userPostRef = ref_1.child(postNickname).child("Post").child(postId);
                    userPostRef.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists())
                            {
                                post_nickname = postNickname;
                                DatabaseReference postRef = ref_1.child(postNickname).child("Post").child(postId);
                                StorageReference postRef1 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child(postNickname).child("Post").child(postId);
                                postRef.addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        //String nickname = snapshot.child("nickname").getValue(String.class);
                                        String title = snapshot.child("postTitle").getValue(String.class);
                                        String detail = snapshot.child("postDetail").getValue(String.class);
                                        String theDate = snapshot.child("postDate").getValue(String.class);
                                        String theHour = snapshot.child("postHour").getValue(String.class);
                                        String theMinute  = snapshot.child("postMinute").getValue(String.class);

                                        postTitle.setText(title);
                                        postDetail.setText(detail);
                                        name.setText(postNickname+"님");
                                        time.setText(theDate+" "+theHour+":"+theMinute);

                                        if(postNickname.equals(HomeFragment.nickname))
                                        {
                                            edit.setVisibility(View.VISIBLE);
                                            delete.setVisibility(View.VISIBLE);
                                        }
                                        else
                                        {
                                            edit.setVisibility(View.GONE);
                                            delete.setVisibility(View.GONE);
                                        }
                                    }

                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {

                                    }
                                });
                                postRef1.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                                    @Override
                                    public void onSuccess(Uri uri) {
                                        Glide.with(context).load(uri).diskCacheStrategy(DiskCacheStrategy.ALL).into(postImage);
                                    }
                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                      //  Toast.makeText(Post.this, "이미지로드실패", Toast.LENGTH_SHORT).show();
                                    }
                                });
                                ref1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(post_nickname).child("Post").child(postId).child("Comment");
                                ref2 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(post_nickname).child("Post").child(postId).child("Like");

                                ref1.addValueEventListener(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        adapter = new CommentItemAdapter();
                                        commentList.setAdapter(adapter);
                                        array = new String [(int)snapshot.getChildrenCount()][4];
                                        commentCount.setText(Integer.toString(((int)snapshot.getChildrenCount())));
                                        int i=0;
                                        for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                                            array[i][0] = dataSnapshot.child("nickname").getValue(String.class);
                                            array[i][1] = dataSnapshot.child("detail").getValue(String.class);
                                            array[i][2] = dataSnapshot.child("commentId").getValue(String.class);
                                            array[i][3] = dataSnapshot.child("postId").getValue(String.class);
                                            i++;
                                        }
                                        for (int j=0; j<(int)snapshot.getChildrenCount();j++)
                                        {
                                            adapter.addItem(new CommentListItem(array[j][0],array[j][1],array[j][2],array[j][3]));
                                        }
                                    }
                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {
                                        Toast.makeText(context, "왜안오는데", Toast.LENGTH_SHORT).show();
                                    }
                                });

                                ref2.addValueEventListener(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        check=false;
                                        array2 = new String [(int)snapshot.getChildrenCount()];
                                        likeCount.setText(Integer.toString(((int)snapshot.getChildrenCount())));
                                        int i = 0;
                                        for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                                            array2[i] = dataSnapshot.child("nickname").getValue(String.class);
                                            i++;
                                        }
                                        for (int j=0; j<(int)snapshot.getChildrenCount();j++)
                                        {
                                            if(HomeFragment.nickname.equals(array2[j]))
                                            {
                                                like.setImageResource(R.drawable.like_black);
                                                check = true;
                                            }
                                        }

                                        if(!check)
                                            like.setImageResource(R.drawable.like_white);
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
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        like.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(check)
                {
                    ref2.child(HomeFragment.nickname).removeValue();
                }else if(!check)
                {
                    LikeClass likeClass = new LikeClass(HomeFragment.nickname, postId);
                    ref2.child(HomeFragment.nickname).setValue(likeClass);
                }

            }
        });


        adapter.setOnItemClickListener(new CommentItemClickListener() {
            @Override
            public void onItemClicked(CommentListItem item) {
                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);
                alertDialogBuilder.setTitle("댓글삭제");
                alertDialogBuilder.setMessage("댓글을 삭제하시겠습니까?");
                alertDialogBuilder.setNegativeButton("아니오",null);
                alertDialogBuilder.setPositiveButton("네", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        adapter.removeItem(item);
                        ((Post)Post.context).commentCount.setText(String.valueOf(adapter.itemList.size()));
                    }
                });
                alertDialogBuilder.show();
            }
        });


        commentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (commentEditText.getText().toString().length() != 0) {
                    commentDetail = commentEditText.getText().toString();
                    commentEditText.setText("");

                    //String commentNickname = MainActivity.nickname;
                    String commentId = ref1.push().getKey();

                    CommentClass commentClass = new CommentClass(commentId, postId, HomeFragment.nickname, commentDetail);
                    ref1.child(commentId).setValue(commentClass);

                    adapter.addItem(new CommentListItem(HomeFragment.nickname ,commentDetail,commentId,postId));
                }
            }
        });

        edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, PostEditScreen.class);
                //================================================
                intent.putExtra("nickname",post_nickname);
                intent.putExtra("postId", postId);
                //========포스트아이디토큰변경예정===============
                context.startActivity(intent);
            }
        });
        toolbar_post.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);
                alertDialogBuilder.setTitle("게시글 삭제");
                alertDialogBuilder.setMessage("게시글을 삭제하시겠습니까?");
                alertDialogBuilder.setNegativeButton("아니오",null);
                alertDialogBuilder.setPositiveButton("네", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
//                        DatabaseReference ref1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("Post").child(postId);
//                        ref1.removeValue();
//                        StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("Post").child(postId);
//                        ref2.delete();
//                        DatabaseReference ref3 = FirebaseDatabase.getInstance().getReference("Healxercise").child("Post").child("Comment").child(postId);
//                        ref3.removeValue();
//                        DatabaseReference ref4 = FirebaseDatabase.getInstance().getReference("Healxercise").child("Post").child("Like").child(postId);
//                        ref4.removeValue();

                        DatabaseReference ref1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("UserAccount").child(HomeFragment.nickname).child("Post").child(postId);
                        ref1.removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child(HomeFragment.nickname).child("Post").child(postId);
                                ref2.delete().addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        finish();
                                    }
                                });
                            }
                        });

//                        StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child(HomeFragment.nickname).child("Post").child(postId);
//                        ref2.delete();
//                        //finish();
                    }
                });
                alertDialogBuilder.show();
            }
        });

    }
}

class CommentListItem{
    private String nickname;
    private String detail;

    private String commentId;
    private String postId;


    public String getCommentNickname() {
        return nickname;
    }
    public void setCommentNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getCommentId() {
        return commentId;
    }
    public void setCommentId(String commentNum) {
        this.commentId = commentId;
    }

    public String getDetail(){ return detail; }
    public void setCommentDetail(String detail){
        this.detail = detail;
    }

    public String getPostId(){return postId;}
    public void setPostId(String postNum){this.postId =postId;}

    CommentListItem(String nickname, String detail, String commentId, String postId) {
        this.nickname = nickname;
        this.detail = detail;
        this.commentId = commentId;
        this.postId = postId;
    }
}

//
//class CommentListItemAdapter extends BaseAdapter{
//    ArrayList<CommentListItem> items = new ArrayList<CommentListItem>();
//    Context context;
//
//    @Override
//    public int getCount() {
//        return items.size();
//    }
//
//    @Override
//    public Object getItem(int position) {
//        return items.get(position);
//    }
//
//    @Override
//    public long getItemId(int position) {
//        return position;
//    }
//
//    @Override
//    public View getView(int position, View convertView, ViewGroup parent) {
//        context = parent.getContext();
//        CommentListItem commentListItem = items.get(position);
//
//        //listview item을 inflate해서 convertview를 참조합니다.
//        if(convertView == null) {
//            LayoutInflater inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
//            convertView = inflater.inflate(R.layout.comment_listview_item, parent, false);
//        }
//
//        //화면에 보여질 데이터를 참조합니다.
//        TextView commentNickname = convertView.findViewById(R.id.commentNickname);
//        TextView commentDetail = convertView.findViewById(R.id.commentDetail);
//        ImageButton commentDelete = convertView.findViewById(R.id.commentDelete);
//
//
//        commentNickname.setText(commentListItem.getCommentNickname());
//        commentDetail.setText(commentListItem.getCommentDetail());
//
//        commentDelete.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);
//                alertDialogBuilder.setTitle("댓글삭제");
//                alertDialogBuilder.setMessage("댓글을 삭제하시겠습니까?");
//                alertDialogBuilder.setNegativeButton("아니오",null);
//                alertDialogBuilder.setPositiveButton("네", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        items.remove(position);
//                        ((Post)Post.context).commentCount.setText(String.valueOf(getCount()));
//                        ((Post)Post.context).adapter.notifyDataSetChanged();
//                    }
//                });
//                alertDialogBuilder.show();
//            }
//        });
//
//        return convertView; //convertView View 객체를 리턴합니다.
//    }
//
//    public void addItem(CommentListItem item) {
//        items.add(item);
//    }
//}

