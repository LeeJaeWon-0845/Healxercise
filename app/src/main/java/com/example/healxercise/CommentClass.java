package com.example.healxercise;

public class CommentClass {
    String commentId, postId, nickname, detail;
    CommentClass(){

    }
    CommentClass(String commentId, String postId, String nickname, String detail)
    {
        this.commentId = commentId;
        this.postId = postId;
        this.nickname = nickname;
        this.detail = detail;
    }

    public String getCommentId() {
        return commentId;
    }
    public void setCommentId(String commentId)
    {
        this.commentId = commentId;
    }

    public String getPostId()
    {
        return postId;
    }
    public void setPostId(String postId)
    {
        this.postId = postId;
    }

    public String getNickname()
    {
        return nickname;
    }
    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }

    public String getDetail()
    {
        return detail;
    }
    public void setDetail(String detail)
    {
        this.detail = detail;
    }
}


