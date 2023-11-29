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

//            postingTitle.setText(postingListItem.getPostingTitle());
//            postingContent.setText(postingListItem.getPostingContent());
//            postingDate.setText(postingListItem.getPostingDate());
//            postingImage.setImageResource(postingListItem.getPostingImage());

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
