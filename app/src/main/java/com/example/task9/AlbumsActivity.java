package com.example.task9;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AlbumsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_albums);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView button1 = findViewById(R.id.AlbumImage1);
        ImageView button2 = findViewById(R.id.AlbumImage2);
        ImageView button3 = findViewById(R.id.AlbumImage3);
        ImageView button4 = findViewById(R.id.AlbumImage4);
        ImageView button5 = findViewById(R.id.AlbumImage5);
        ImageView button6 = findViewById(R.id.AlbumImage6);
        ImageView button7 = findViewById(R.id.AlbumImage7);
        ImageView button8 = findViewById(R.id.AlbumImage8);
        ImageView button9 = findViewById(R.id.AlbumImage9);
        ImageView button10 = findViewById(R.id.AlbumImage10);

        button1.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button2.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button2.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button3.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button4.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button5.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button6.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button7.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button8.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button9.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });

        button10.setOnClickListener(v -> {
            Intent intent = new Intent(AlbumsActivity.this, PopularActivity.class);
            startActivity(intent);
        });
    }
}