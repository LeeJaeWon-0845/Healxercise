package com.example.healxercise;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CommentItemViewHolder extends RecyclerView.ViewHolder {
    TextView commentNickname;
    TextView commentDetail;
    ImageView commentDelete;
    public CommentItemViewHolder(@NonNull View itemView) {
        super(itemView);
        commentNickname = itemView.findViewById(R.id.commentNickname);
        commentDetail = itemView.findViewById(R.id.commentDetail);
        commentDelete = itemView.findViewById(R.id.commentDelete);
    }

    public void bind(CommentListItem item , CommentItemClickListener listener){
        commentNickname.setText(item.getCommentNickname());
        commentDetail.setText(item.getCommentDetail());
        commentDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onItemClicked(item);
            }
        });
    }
}
