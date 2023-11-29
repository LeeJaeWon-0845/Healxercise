package com.example.healxercise;

public class PostClass {
    String postTitle, postDetail, postDate, postHour, postMinute, postId,nickname;
    PostClass(){

    }

    PostClass(String postTitle, String postDetail, String postDate, String postHour, String postMinute, String postId){this.nickname=nickname;
        this.postTitle=postTitle;
        this.postDetail=postDetail;
        this.postDate=postDate;
        this.postHour=postHour;
        this.postMinute=postMinute;
        this.postId=postId;
    }

    public String getNickname(){
        return nickname;
    }
    public void setNickname(String nickname)
    {
        this.nickname = nickname;
    }
    public String getPostTitle()
    {
        return postTitle;
    }
    public void setPostTitle(String postTitle) {
        this.postTitle = postTitle;
    }

    public String getPostDetail()
    {
        return postDetail;
    }
    public void setPostDetail(String postDetail)
    {
        this.postDetail=postDetail;
    }

    public String getPostDate()
    {
        return postDate;
    }

    public void setPostDate(String postDate)
    {
        this.postDate=postDate;
    }

    public String getPostHour()
    {
        return postHour;
    }
    public void setPostHour(String postHour)
    {
        this.postHour=postHour;
    }

    public String getPostMinute()
    {
        return postMinute;
    }
    public void setPostMinute(String postMinute)
    {
        this.postMinute=postMinute;
    }
    public String getPostId()
    {
        return postId;
    }
    public void setPostId(String postId)
    {
        this.postId=postId;
    }
}
