package com.example.healxercise;

public class UserChallenge {

    private String nickname;
    private int progressDate;
    private int currentCount;
    private int challType;
    private int totalDate;

    public UserChallenge() {

    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public int getProgressDate() {
        return progressDate;
    }

    public void setProgressDate(int progressDate) {
        this.progressDate = progressDate;
    }

    public int getCurrentCount() {
        return currentCount;
    }

    public void setCurrentCount(int currentCount) {
        this.currentCount = currentCount;
    }

    public int getChallType() {
        return challType;
    }

    public void setChallType(int challType) {
        this.challType = challType;
    }

    public int getTotalDate() {
        return totalDate;
    }

    public void setTotalDate(int totalDate) {
        this.totalDate = totalDate;
    }


}
