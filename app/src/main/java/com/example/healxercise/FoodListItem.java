package com.example.healxercise;

import android.net.Uri;

public class FoodListItem {
    String foodMeal; //식사 시간 : 아침, 점심, 저녁 등
    private String foodText; //식사 내용
    private String foodImg; //식사 이미지
    private Uri foodUri;

    public FoodListItem() {
    } //생성자 메소드

    public void setFoodMeal(String foodMeal) {
        this.foodMeal = foodMeal;
    }

    public String getFoodMeal() {
        return foodMeal;
    }

    public void setFoodText(String foodText) {
        this.foodText = foodText;
    }

    public String getFoodText() {
        return foodText;
    }

    public void setFoodImg(String foodImg) {
        this.foodImg = foodImg;
    }

    public String getFoodImg() {
        return foodImg;
    }

    public void setFoodUri(Uri foodUri) { this.foodUri = foodUri;}
    public Uri getFoodUri() {return foodUri;}

    FoodListItem(String foodText, String foodImg) {
        this.foodText = foodText;
        this.foodImg = foodImg;
    }

    FoodListItem(String foodMeal, String foodText, Uri foodUri) {
        this.foodMeal = foodMeal;
        this.foodText = foodText;
        this.foodUri = foodUri;
    }
}
