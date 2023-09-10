package com.example.healxercise;

public class MatchingListItem {
    private String title; //제목
    private String location; //장소
    private String date; //날짜
    private String time; //시간
    private String nop; //인원수
    private String workType; //운동 종류
    private String level; //난이도
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getNop() {
        return nop;
    }

    public void setNop(String nop) {
        this.nop = nop;
    }

    public String getWorkType() {
        return workType;
    }

    public void setWorkType(String workType) {
        this.workType = workType;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    MatchingListItem(String title, String location, String date, String time, String nop, String workType, String level) {
        this.title = title;
        this.location = location;
        this.date = date;
        this.time = time;
        this.nop = nop;
        this.workType = workType;
        this.level = level;
    }
}