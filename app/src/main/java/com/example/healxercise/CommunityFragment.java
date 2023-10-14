package com.example.healxercise;

import android.content.ClipData;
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
import androidx.viewpager2.widget.ViewPager2;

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

    //커뮤니티 게시글 목록 어댑터
    public PostingListAdapter adapter;

    //광고 이미지 어댑터
    ViewPager2 adView;
    ItemAdapter itemAdapter;
    int[] images = {R.drawable.communityad, R.drawable.communityad, R.drawable.communityad, R.drawable.communityad};
    FloatingActionButton postingBtn;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_community, container, false);

        adView = view.findViewById(R.id.communityAdViewPager);
        itemAdapter = new ItemAdapter(images);

        adView.setAdapter(itemAdapter);

        ListView list = view.findViewById(R.id.listView);

        adapter = new PostingListAdapter();
        list.setOnScrollChangeListener(new View.OnScrollChangeListener() {
            @Override
            public void onScrollChange(View v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                if ((!v.canScrollVertically(1))){
                    for (int i = 0; i<10;i++){
                        adapter.addItem(new PostingListItem("히든 게시물","내용입니다","10/9 17:50",R.drawable.healin));
                        adapter.notifyDataSetChanged();
                    }

                }
            }
        });
        list.setAdapter(adapter);

        //adapter.addItem(new PostingListItem("헬스고수님들 인사박습니다.","헬스 시작한지 3개월 조금 넘었고 주 6일 운동합니다 " +
        //        "3개월 동안 몸무게 2kg 늘었고 골격근량 1kg 늘었는데 괜찮은 페이스인가요?",R.drawable.community));

        adapter.addItem(new PostingListItem("헬스고수님들 인사박습니다.","헬스 시작한지 3개월 조금 넘었고 주 6일 운동합니다 3개월 동안 몸무게 2kg...","10/10 17:50",R.drawable.community));
        adapter.addItem(new PostingListItem("명지대 앞 바나나헬스장 어때?","내일부터 운동 시작해보려고 하는데 너무 고민이야 다녀본 사람 있으면 댓글달아주라","10/09 14:00",R.drawable.food));
        adapter.addItem(new PostingListItem("바나나 헬스장에서 같이 운동하실분.","내일 7시에 갈 예정인데 혹시 나랑같이 운동할사람 있나 등할거임","10/09 12:21",R.drawable.home));
        adapter.addItem(new PostingListItem("오늘 저녁 7시에 한강 뛸사람~!","ㅈㄱㄴ","10/09 09:50",R.drawable.matching));
        adapter.addItem(new PostingListItem("프로틴 요즘 뭐가 좋나요?","운동은 하고 있고 일반식 먹고있는데 근육이 잘안붙는거 같아서요 추천할만한거 있나요?","10/08 22:35",R.drawable.ic_launcher_foreground));
        adapter.addItem(new PostingListItem("보충제 말고 추가로 먹으면 좋은거","BCAA , 크레아틴 등등 추천좀","10/08 19:50",R.drawable.ic_launcher_background));
        adapter.addItem(new PostingListItem("분할 어떻게 가져가는게 좋을까요?","현재 2분할로 상하체 조지고있는데 3분할이 좋을까요?","10/08 18:40",R.drawable.community));
        adapter.addItem(new PostingListItem("스트랩 추천받습니다","3대운동 시작해보려고 하는데 악력이 많이 부족해서 스트랩하나 장만하려고하는데 추천받습니다.","10/07 23:50",R.drawable.food));
        adapter.addItem(new PostingListItem("3대 500이상만 ","너 3대 500아니잖아 나가","10/07 17:33",R.drawable.home));
        adapter.addItem(new PostingListItem("물만 먹어도 살찌는데 어떻게 하나요?","ㅈㄱㄴ 입니다 말그대로 물만 먹어도 살찌는데 이거 심각한건가요?","10/07 12:51",R.drawable.matching));
        adapter.addItem(new PostingListItem("운동안하면 돼지되나요?","내용입니다","10/05 12:20",R.drawable.ic_launcher_foreground));
        adapter.addItem(new PostingListItem("ㅎㅊㅅ 로이더인가요?","궁금합니다!","10/04 11:22",R.drawable.ic_launcher_background));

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

        TextView postingTitle = convertView.findViewById(R.id.postingTitle);
        TextView postingContent = convertView.findViewById(R.id.postingContent);
        TextView postingDate = convertView.findViewById(R.id.postingDate);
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

class PostingListItem{
    private String postingTitle;
    private String postingDate;

    private String postingContent;
    private int postingImage;


    public String getPostingTitle() {
        return postingTitle;
    }

    public void setpostingName(String postingTitle) {
        this.postingTitle = postingTitle;
    }

    public String getPostingContent() {
        return postingContent;
    }

    public void setpostingContent(String postingContent) {
        this.postingContent = postingContent;
    }
    public String getPostingDate() {
        return postingDate;
    }

    public void setPostingDate(String postingDate) {
        this.postingDate = postingDate;
    }


    public int getPostingImage() {
        return postingImage;
    }

    public void setpostingName(int postingImage) {
        this.postingImage = postingImage;
    }


    PostingListItem(String postingTitle,String postingContent,String postingDate, int postingImage) {

        this.postingTitle = postingTitle;
        this.postingContent = postingContent;
        this.postingDate = postingDate;
        this.postingImage = postingImage;
    }
}