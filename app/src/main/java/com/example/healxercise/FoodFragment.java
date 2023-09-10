package com.example.healxercise;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class FoodFragment extends Fragment {

    LinearLayout recipeLayout, restaurantLayout;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_food, container, false);

        recipeLayout = view.findViewById(R.id.recipeLayout);
        restaurantLayout = view.findViewById(R.id.restaurantLayout);

        recipeLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), RecipeList.class);
                getActivity().startActivity(intent);
            }
        });

        restaurantLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), RestaurantLocation.class);
                getActivity().startActivity(intent);
            }
        });

        return view;
    }
}
