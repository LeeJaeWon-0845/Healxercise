package com.example.healxercise;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

import java.util.List;

public class CommentItemViewHolder extends RecyclerView.ViewHolder {

    private Context context;
    TextView commentNickname;
    TextView commentDetail;
    ImageView commentDelete, pp;

    String commentNum, postNum;
    public CommentItemViewHolder(@NonNull View itemView, Context context) {
        super(itemView);
        this.context = context;

        commentNickname = itemView.findViewById(R.id.commentNickname);
        commentDetail = itemView.findViewById(R.id.commentDetail);
        commentDelete = itemView.findViewById(R.id.commentDelete);
        pp = itemView.findViewById(R.id.commentpp);
    }

    public void bind(CommentListItem item , CommentItemClickListener listener){
        commentNickname.setText(item.getCommentNickname());
        commentDetail.setText(item.getDetail());


        if (!item.getCommentNickname().equals(HomeFragment.nickname)){
            commentDelete.setVisibility(View.GONE);
        }

        StorageReference ref2 = FirebaseStorage.getInstance().getReference("Healxercise").child("UserAccount").child("ProfileImage").child(item.getCommentNickname());

        ref2.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
            @Override
            public void onSuccess(Uri uri) {
                Glide.with(itemView.getContext()).load(uri).diskCacheStrategy(DiskCacheStrategy.ALL).into(pp);
            }

        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
               // Toast.makeText(itemView.getContext(), "이미지로드실패", Toast.LENGTH_SHORT).show();
            }
        });

        commentDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);
                alertDialogBuilder.setTitle("댓글삭제");
                alertDialogBuilder.setMessage("댓글을 삭제하시겠습니까?");
                alertDialogBuilder.setNegativeButton("아니오",null);
                alertDialogBuilder.setPositiveButton("네", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        DatabaseReference ref1 = FirebaseDatabase.getInstance().getReference("Healxercise").child("Post").child("Comment").child(item.getPostId()).child(item.getCommentId());
                        ref1.removeValue();
                    }
                });
                alertDialogBuilder.show();


            }
        });
    }

    public Bitmap blobToBitmap(String blobString){
        byte[] imageBytes = Base64.decode(blobString, Base64.DEFAULT);
        Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
        return bitmap;
    }
}
