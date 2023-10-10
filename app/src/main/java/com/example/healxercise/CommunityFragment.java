package com.example.healxercise;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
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

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class CommunityFragment extends Fragment {

    private AppCompatActivity cm;

    public void onAttach(Context context) {
        super.onAttach(context);
        cm = (AppCompatActivity) context;
    }
    public void onResume() {
        super.onResume();
        cm.setTitle("커뮤니티");
    }
    public PostingListAdapter adapter;
    FloatingActionButton postingBtn;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_community, container, false);
        ListView list = view.findViewById(R.id.listView);

        adapter = new PostingListAdapter();

        list.setOnScrollChangeListener(new View.OnScrollChangeListener() {
            @Override
            public void onScrollChange(View v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                if ((!v.canScrollVertically(1))){
                    for (int i = 0; i<10;i++){
                        adapter.addItem(new PostingListItem("히든 게시물",R.drawable.healin));
                        adapter.notifyDataSetChanged();
                    }

                }
            }
        });
        list.setAdapter(adapter);
        adapter.addItem(new PostingListItem("안녕하세요",R.drawable.community));
        adapter.addItem(new PostingListItem("안녕하세요2",R.drawable.food));
        adapter.addItem(new PostingListItem("안녕하세요3",R.drawable.home));
        adapter.addItem(new PostingListItem("안녕하세요4",R.drawable.matching));
        adapter.addItem(new PostingListItem("안녕하세요5",R.drawable.ic_launcher_foreground));
        adapter.addItem(new PostingListItem("안녕하세요6",R.drawable.ic_launcher_background));
        adapter.addItem(new PostingListItem("안녕하세요",R.drawable.community));
        adapter.addItem(new PostingListItem("안녕하세요2",R.drawable.food));
        adapter.addItem(new PostingListItem("안녕하세요3",R.drawable.home));
        adapter.addItem(new PostingListItem("안녕하세요4",R.drawable.matching));
        adapter.addItem(new PostingListItem("안녕하세요5",R.drawable.ic_launcher_foreground));
        adapter.addItem(new PostingListItem("안녕하세요6",R.drawable.ic_launcher_background));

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

        if(convertView == null) {
            LayoutInflater inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.posting_list, parent, false);
        }

        TextView postingName = convertView.findViewById(R.id.postingName);
        ImageView postingImage = convertView.findViewById(R.id.postingImage);
        LinearLayout linearLayout = convertView.findViewById(R.id.postingLayout);

        postingName.setText(postingListItem.getPostingName());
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

class PostingListItem{
    private String postingName;
    private int postingImage;


    public String getPostingName() {
        return postingName;
    }

    public void setpostingName(String postingName) {
        this.postingName = postingName;
    }

    public int getPostingImage() {
        return postingImage;
    }

    public void setpostingName(int postingImage) {
        this.postingImage = postingImage;
    }


    PostingListItem(String postingName, int postingImage) {
        this.postingName = postingName;
        this.postingImage = postingImage;
    }
}