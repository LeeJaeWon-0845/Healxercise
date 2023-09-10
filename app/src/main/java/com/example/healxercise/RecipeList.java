package com.example.healxercise;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class RecipeList extends AppCompatActivity {
    GridView gv;
    public RecipeListAdapter adapter;
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.recipe_list);
        adapter = new RecipeListAdapter();
        gv=findViewById(R.id.recipeGv);

        gv.setAdapter(adapter);
        adapter.addItem(new RecipeListItem("닭가슴살볶음밥","단백질 35g, 탄수화물 15g, 지방5g",R.drawable.food3));
        adapter.addItem(new RecipeListItem("파프리카잡채","단백질 15g, 탄수화물 15g, 지방15g",R.drawable.food1));
        adapter.addItem(new RecipeListItem("피망볶음","단백질 20g, 탄수화물 20g, 지방 20g",R.drawable.food2));
        adapter.addItem(new RecipeListItem("닭가슴살볶음밥","단백질 35g, 탄수화물 15g, 지방5g",R.drawable.food3));
        adapter.addItem(new RecipeListItem("파프리카잡채","단백질 15g, 탄수화물 15g, 지방15g",R.drawable.food1));
        adapter.addItem(new RecipeListItem("피망볶음","단백질 20g, 탄수화물 20g, 지방 20g",R.drawable.food2));
        adapter.addItem(new RecipeListItem("닭가슴살볶음밥","단백질 35g, 탄수화물 15g, 지방5g",R.drawable.food3));
        adapter.addItem(new RecipeListItem("파프리카잡채","단백질 15g, 탄수화물 15g, 지방15g",R.drawable.food1));
        adapter.addItem(new RecipeListItem("피망볶음","단백질 20g, 탄수화물 20g, 지방 20g",R.drawable.food2));
        adapter.addItem(new RecipeListItem("닭가슴살볶음밥","단백질 35g, 탄수화물 15g, 지방5g",R.drawable.food3));
        adapter.addItem(new RecipeListItem("파프리카잡채","단백질 15g, 탄수화물 15g, 지방15g",R.drawable.food1));
        adapter.addItem(new RecipeListItem("피망볶음","단백질 20g, 탄수화물 20g, 지방 20g",R.drawable.food2));
        adapter.addItem(new RecipeListItem("닭가슴살볶음밥","단백질 35g, 탄수화물 15g, 지방5g",R.drawable.food3));
        adapter.addItem(new RecipeListItem("파프리카잡채","단백질 15g, 탄수화물 15g, 지방15g",R.drawable.food1));
        adapter.addItem(new RecipeListItem("피망볶음","단백질 20g, 탄수화물 20g, 지방 20g",R.drawable.food2));
        adapter.addItem(new RecipeListItem("닭가슴살볶음밥","단백질 35g, 탄수화물 15g, 지방5g",R.drawable.food3));




    }
}

class RecipeListItem{
    private String recipeName;
    private String recipeNutrient;
    private int recipeImage;

    public String getrecipeName() {
        return recipeName;
    }
    public void setrecipeName(String postingName) {
        this.recipeName = recipeName;
    }

    public int getrecipeImage() {
        return recipeImage;
    }
    public void setrecipeImage(int postingImage) {
        this.recipeImage = postingImage;
    }

    public String getrecipeNutrient() {
        return recipeNutrient;
    }
    public void setrecipeNutrient(String recipeNutrient) {
        this.recipeNutrient = recipeNutrient;
    }


    RecipeListItem(String recipeName, String recipeNutrient, int recipeImage) {
        this.recipeName = recipeName;
        this.recipeImage = recipeImage;
        this.recipeNutrient = recipeNutrient;
    }


}

class RecipeListAdapter extends BaseAdapter {
    ArrayList<RecipeListItem> items = new ArrayList<RecipeListItem>();
    Context context;

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        context = parent.getContext();
        RecipeListItem recipeListItem = items.get(position);

        if(convertView == null) {
            LayoutInflater inflater = (LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.recipe_gridview_item, parent, false);
        }

        TextView recipeName = convertView.findViewById(R.id.recipeName);
        TextView recipeNutrient = convertView.findViewById(R.id.nutrient);
        ImageView recipeImage = convertView.findViewById(R.id.recipeImage);
        LinearLayout linearLayout = convertView.findViewById(R.id.recipeLayout);

        recipeName.setText(recipeListItem.getrecipeName());
        recipeNutrient.setText(recipeListItem.getrecipeNutrient());
        recipeImage.setImageResource(recipeListItem.getrecipeImage());

        linearLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, RecipeDetail.class);
                context.startActivity(intent);
            }
        });

        return convertView; //convertView View 객체를 리턴합니다.
    }

    public void addItem(RecipeListItem item) {
        items.add(item);
    }
}