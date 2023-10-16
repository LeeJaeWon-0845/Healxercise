package com.example.healxercise;

import android.content.Context;
import android.content.Intent;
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

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class mypost extends AppCompatActivity {
    public PostingListAdapter adapter;
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.mypost);

        TextView title = findViewById(R.id.toolbar_title);
        ImageButton back = findViewById(R.id.toolbar_exit);

        title.setText("내 게시물 보기");

        ListView postlist = (ListView) findViewById(R.id.mypost);

        adapter = new PostingListAdapter();
        postlist.setAdapter(adapter);

        adapter.addItem(new PostingListItem("안녕하세요","내용입니다","10/09 17:50",R.drawable.community));
        adapter.addItem(new PostingListItem("안녕하세요","내용입니다","10/09 17:50",R.drawable.community));
        adapter.addItem(new PostingListItem("안녕하세요","내용입니다","10/09 17:50",R.drawable.community));

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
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

            if(convertView == null) {
                LayoutInflater inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                convertView = inflater.inflate(R.layout.posting_list, parent, false);
            }

            TextView postingTitle = convertView.findViewById(R.id.postingTitle);
            TextView postingContent= convertView.findViewById(R.id.postingContent);
            TextView postingDate= convertView.findViewById(R.id.postingDate);
            ImageView postingImage = convertView.findViewById(R.id.postingImage);
            LinearLayout linearLayout = convertView.findViewById(R.id.postingLayout);

            postingTitle.setText(postingListItem.getPostingTitle());
            postingContent.setText(postingListItem.getPostingContent());
            postingDate.setText(postingListItem.getPostingDate());
            postingImage.setImageResource(postingListItem.getPostingImage());

            linearLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, Post.class);
                    context.startActivity(intent);

                }
            });

            return convertView; //convertView View 객체를 리턴합니다.
        }

        public void addItem(PostingListItem item) {
            items.add(item);
        }

    }
}
