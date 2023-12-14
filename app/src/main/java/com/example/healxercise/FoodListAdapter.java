package com.example.healxercise;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class FoodListAdapter extends BaseAdapter {
    private ArrayList<FoodListItem> foodItemList = new ArrayList<FoodListItem>();

    public FoodListAdapter() {
    }

    @Override
    public int getCount() {
        return foodItemList.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final int pos = position;
        final Context context = parent.getContext();

        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.foodlist, parent, false);
        }

        ImageView imageView = convertView.findViewById(R.id.foodItemImage);
        TextView meal = convertView.findViewById(R.id.foodItemMeal);
        TextView foodText = convertView.findViewById(R.id.foodItemText);

        FoodListItem foodListItem = foodItemList.get(position);
        Log.e("foodie", foodListItem.getFoodUri().toString());

        Picasso.get().load(foodListItem.getFoodUri()).into(imageView);
        //imageView.setImageURI(Uri.parse(foodListItem.getFoodImg()));
        meal.setText(foodListItem.getFoodMeal());
        foodText.setText(foodListItem.getFoodText());

        return convertView;
    }

    //아이템 데이터 추가를 위한 함수
    public void addItem(FoodListItem item) {
        foodItemList.add(item);
    }
    public void clearData() {
        foodItemList.clear();
        notifyDataSetChanged();
    }
}
