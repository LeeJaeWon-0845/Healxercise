package com.example.healxercise;

public class MatchingListItem {

    private String theDate,theHour,theMinute, workType, level, nop, title, location, nickname, matchingId;
    public String getTheDate() {
        return theDate;
    }
    public void setTheDate(String theDate) {
        this.theDate = theDate;
    }


    public String getTheHour() {
        return theHour;
    }
    public void setTheHour(String theHour) {
        this.theHour = theHour;
    }


    public String getTheMinute(){return theMinute;}
    public void setTheMinute(String theMinute){this.theMinute = theMinute;}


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

    public String getNop() {
        return nop;
    }
    public void setNop(String nop) {
        this.nop = nop;
    }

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



    public String getNickname(){return nickname;}
    public void setNickname(String nickname){this.nickname = nickname;};

    public String getMatchingId(){return matchingId;}
    public void setMatchingId(String matcingId){this.matchingId= matcingId;}





//    private String theDate,theHour,theMinute, workType, level, nop, title, location, nickname;

    MatchingListItem(String theDate,String theHour,String theMinute, String workType, String level, String nop, String title, String location, String nickname, String matchingId) {
        this.theDate = theDate;
        this.theHour = theHour;
        this.theMinute = theMinute;
        this.workType = workType;
        this.level = level;
        this.nop = nop;
        this.title = title;
        this.location = location;
        this.nickname = nickname;
        this.matchingId = matchingId;
    }
}