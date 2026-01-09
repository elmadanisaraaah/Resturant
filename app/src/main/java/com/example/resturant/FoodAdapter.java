package com.example.resturant;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class FoodAdapter extends ArrayAdapter<Food> {

    Activity activity;
    ArrayList<Food> foods;

    public FoodAdapter(Activity activity, ArrayList<Food> foods) {
        super(activity, R.layout.item_food, foods);
        this.activity = activity;
        this.foods = foods;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = activity.getLayoutInflater()
                    .inflate(R.layout.item_food, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.imgFood);
        TextView name = convertView.findViewById(R.id.txtFoodName);

        Food food = foods.get(position);

        img.setImageResource(food.imageResId);
        name.setText(food.name);

        return convertView;
    }
}

