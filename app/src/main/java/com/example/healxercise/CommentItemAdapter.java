package com.example.healxercise;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class CommentItemAdapter extends RecyclerView.Adapter<CommentItemViewHolder> {

    public List<CommentListItem> itemList = new ArrayList<CommentListItem>();
    private CommentItemClickListener clickListener;

    public void updateItems(List<CommentListItem> list) {
        itemList = list;         //변경된 commentListItem을 받아옴
        notifyDataSetChanged();
    }

    public void addItem(CommentListItem item) {
        itemList.add(item);
        notifyItemInserted(itemList.size() - 1);    //댓글이 추가되었음을 notify
    }

    public void removeItem(CommentListItem item){
        // TODO : itemList에서 item의 id가 일치하는 항목 삭제
        itemList.remove(item);
        notifyDataSetChanged();
    }

    public void setOnItemClickListener(CommentItemClickListener onClickListener){
        this.clickListener = onClickListener;
    }

    @NonNull
    @Override
    public CommentItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = (LayoutInflater) parent.getContext().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view = layoutInflater.inflate(R.layout.comment_listview_item, parent, false);
        return new CommentItemViewHolder(view, view.getContext());
    }

    @Override
    public void onBindViewHolder(@NonNull CommentItemViewHolder holder, int position) {
        holder.bind(itemList.get(position), clickListener);
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }
}


