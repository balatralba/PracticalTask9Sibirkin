package com.example.task9;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PopularActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_popular);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ConstraintLayout button1 = findViewById(R.id.SongLink1);
        ConstraintLayout button2 = findViewById(R.id.SongLink2);
        ConstraintLayout button3 = findViewById(R.id.SongLink3);
        ConstraintLayout button4 = findViewById(R.id.SongLink4);
        ConstraintLayout button5 = findViewById(R.id.SongLink5);
        ConstraintLayout button6 = findViewById(R.id.SongLink6);
        ConstraintLayout button7 = findViewById(R.id.SongLink7);
        ConstraintLayout button8 = findViewById(R.id.SongLink8);

        button1.setOnClickListener(v -> {
            Intent intent = new Intent(PopularActivity.this, PlayActivity.class);
            startActivity(intent);
        });
        button2.setOnClickListener(v -> {
            Intent intent = new Intent(PopularActivity.this, PlayActivity.class);
            startActivity(intent);
        });
        button3.setOnClickListener(v -> {
            Intent intent = new Intent(PopularActivity.this, PlayActivity.class);
            startActivity(intent);
        });
        button4.setOnClickListener(v -> {
            Intent intent = new Intent(PopularActivity.this, PlayActivity.class);
            startActivity(intent);
        });
        button5.setOnClickListener(v -> {
            Intent intent = new Intent(PopularActivity.this, PlayActivity.class);
            startActivity(intent);
        });
        button6.setOnClickListener(v -> {
            Intent intent = new Intent(PopularActivity.this, PlayActivity.class);
            startActivity(intent);
        });
        button7.setOnClickListener(v -> {
            Intent intent = new Intent(PopularActivity.this, PlayActivity.class);
            startActivity(intent);
        });
        button8.setOnClickListener(v -> {
            Intent intent = new Intent(PopularActivity.this, PlayActivity.class);
            startActivity(intent);
        });
    }
}