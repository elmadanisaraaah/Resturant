package com.example.resturant;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        ImageView img = findViewById(R.id.imgFood);
        TextView txt = findViewById(R.id.txtFood);

        txt.setText(getIntent().getStringExtra("name"));
        img.setImageResource(getIntent().getIntExtra("img", 0));
    }
}