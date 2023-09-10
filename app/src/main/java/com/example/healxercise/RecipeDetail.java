package com.example.healxercise;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class RecipeDetail extends AppCompatActivity {
    TextView foodName, foodIngredient, foodRecipe;
    ImageView foodImage;
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        setContentView(R.layout.recipe_detail);
        foodName = findViewById(R.id.foodName);
        foodIngredient=findViewById(R.id.foodIngredient);
        foodRecipe = findViewById(R.id.foodRecipe);

        foodImage = findViewById(R.id.foodImage);
    }
}
