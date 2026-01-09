package com.example.resturant;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SpinnerActivity extends AppCompatActivity {

    Spinner spinner;
    Button btnNext;
    ArrayList<Food> foods;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner);

        spinner = findViewById(R.id.spinner);
        btnNext = findViewById(R.id.btnNext);

        // DATA
        foods = new ArrayList<>();
        foods.add(new Food(R.drawable.pizza, "Pizza"));
        foods.add(new Food(R.drawable.burger, "Burger"));
        foods.add(new Food(R.drawable.pasta, "Pasta"));
        foods.add(new Food(R.drawable.salad, "Salad"));

        // NAMES FOR SPINNER
        ArrayList<String> names = new ArrayList<>();
        for (Food f : foods) {
            names.add(f.name);
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item,
                        names);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinner.setAdapter(adapter);

        // GO TO LISTVIEW
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(this, ListActivity.class);
            startActivity(intent);
        });
    }
}
