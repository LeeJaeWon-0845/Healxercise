package com.example.healxercise;

public class GymListItem {

    private String imgSrc;
    private String gymName;
    private String gymRep;
    private String gymAdd;
    private String gymNumber;

    private String gymDistance;

    public String getImgSrc() {return imgSrc;}

    public void setImgSrc(String imgSrc) {this.imgSrc = imgSrc;}

    public String getGymName() {return gymName;}

    public void setGymName(String gymName) {this.gymName = gymName;}

    public String getGymRep() {return gymRep;}

    public void setGymRep(String gymRep) {this.gymRep = gymRep;}

    public String getGymAdd() {return gymAdd;}

    public void setGymAdd(String gymAdd) {this.gymAdd = gymAdd;}

    public String getGymNumber() {return gymNumber;}

    public void setGymNumber(String gymNumber) {this.gymNumber = gymNumber;}

    public String getGymDistance() {return gymDistance;}

    public void setGymDistance(String gymDistance) {this.gymDistance = gymDistance;}

    GymListItem(String imgSrc, String name, String rep, String add, String number, String distance) {
        this.imgSrc = imgSrc;
        this.gymName = name;
        this.gymRep = rep;
        this.gymAdd = add;
        this.gymNumber = number;
        this.gymDistance = distance;
    }
}
