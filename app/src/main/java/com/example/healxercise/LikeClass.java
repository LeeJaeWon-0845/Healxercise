package com.example.healxercise;

public class LikeClass {
    LikeClass()
    {

    }

    String nickname, postId;
    LikeClass(String nickname, String postId)
    {
        this.nickname = nickname;
        this.postId = postId;
    }

    public String getNickname() {
        return nickname;
    }

    public String getPostId() {
        return postId;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setPostId(String postId) {
        this.postId = postId;
    }
}
