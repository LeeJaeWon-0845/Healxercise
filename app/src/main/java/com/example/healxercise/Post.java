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
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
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

import com.google.android.material.navigation.NavigationBarView;

import java.util.ArrayList;

import de.hdodenhof.circleimageview.CircleImageView;

public class Post extends AppCompatActivity {

    CircleImageView pp;

    NestedScrollView sv;
    ImageView like, postImage;
    TextView name, postTitle, postDetail, likeCount, commentCount, edit, delete;
    Button commentButton;
    RecyclerView commentList;
    EditText commentEditText;
    public static Context context;
    public CommentItemAdapter adapter;

    String commentCountAmount;
    int i = 0;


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

        adapter = new CommentItemAdapter();

        like.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(i == 0)
                {
                    like.setImageResource(R.drawable.like_black);
                    String likeCountAmount = likeCount.getText().toString();
                    int amount = Integer.parseInt(likeCountAmount);
                    amount++;
                    likeCountAmount = String.valueOf(amount);
                    likeCount.setText(likeCountAmount);
                    i=1;
                }
                else
                {
                    like.setImageResource(R.drawable.like_white);
                    String likeCountAmount = likeCount.getText().toString();
                    int amount = Integer.parseInt(likeCountAmount);
                    amount--;
                    likeCountAmount = String.valueOf(amount);
                    likeCount.setText(likeCountAmount);
                    i=0;
                }


            }
        });

        commentList.setAdapter(adapter);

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
                    adapter.addItem(new CommentListItem("닉네임",commentEditText.getText().toString()));

                    commentEditText.setText("");

                    commentCountAmount = commentCount.getText().toString();
                    int amount = Integer.parseInt(commentCountAmount);
                    amount++;
                    commentCountAmount = String.valueOf(amount);
                    commentCount.setText(commentCountAmount);



                    // int itemCount = adapter.itemList.size();
//                    int totalheight=0;
//                    int desiredWidth = View.MeasureSpec.makeMeasureSpec(commentList.getWidth(), View.MeasureSpec.AT_MOST);
//                    //입력한 크기 및 모드를 기반으로 측정 사양을 생성
//
//
//                    for(int i = 0; i<itemCount; i++){
//                        View listItem = adapter.getView(i, null, commentList);
//                        listItem.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);
//                        //  Toast.makeText(getApplicationContext(), String.valueOf(listItem.getMeasuredHeight()).toString(),Toast.LENGTH_SHORT).show();
//                        totalheight += listItem.getMeasuredHeight();
//                        Log.d("PYC", String.valueOf(listItem.getMeasuredHeight()));
//                        Log.d("PYC", "TotalHeight" + totalheight);
//                        // Toast.makeText(getApplicationContext(), String.valueOf(listItem.getMeasuredHeight()).toString(),Toast.LENGTH_SHORT).show();
//                    }
//                    int totalDividersHeight = commentList.getDividerHeight() * (itemCount- 1);
//                    totalheight = totalheight + totalDividersHeight;
//
//                    ViewGroup.LayoutParams params = commentList.getLayoutParams();
//                    params.height = totalheight;
//
//                    commentList.setLayoutParams(params);
//                    commentList.requestLayout();


                }

            }
        });

        edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "수정하기 버튼", Toast.LENGTH_SHORT).show();
            }
        });

        delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(), "삭제하기 버튼", Toast.LENGTH_SHORT).show();
            }
        });

    }

}

class CommentListItem{
    private String nickname;
    private String comment;

    private int commentNum;


    public String getCommentNickname() {
        return nickname;
    }

    public void setCommentNickname(String nickname) {
        this.nickname = nickname;
    }


    public int getCommentNum() {
        return commentNum;
    }

    public void setCommentNickname(int commentNum) {
        this.commentNum = commentNum;
    }

    public String getCommentDetail(){ return comment; }

    public void setCommentDetail(String comment){
        this.comment = comment;
    }

    CommentListItem(String nickname, String comment) {
        this.nickname = nickname;
        this.comment = comment;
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

