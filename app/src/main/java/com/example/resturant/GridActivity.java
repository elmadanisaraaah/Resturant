package com.example.resturant;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class GridActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid);

        GridView gridView = findViewById(R.id.gridView);

        ArrayList<Food> foods = new ArrayList<>();
        foods.add(new Food(R.drawable.pizza, "Pizza"));
        foods.add(new Food(R.drawable.burger, "Burger"));
        foods.add(new Food(R.drawable.pasta, "Pasta"));
        foods.add(new Food(R.drawable.salad, "Salad"));

        FoodAdapter adapter = new FoodAdapter(this, foods);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Food f = foods.get(position);

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("name", f.name);
            intent.putExtra("img", f.imageResId);
            startActivity(intent);
        });
    }
}