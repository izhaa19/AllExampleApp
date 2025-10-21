package com.example.allexampleapp.acara40;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import com.example.allexampleapp.R;
import com.example.allexampleapp.acara37.JsonParseActivity;
import com.example.allexampleapp.acara38.JSONAPIActivity;   // ✅ diarahkan ke package acara38
import com.example.allexampleapp.acara39.MovieDBActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara40_activitymain);

        ImageView btnJsonParse = findViewById(R.id.btnJsonParse);
        ImageView btnJsonApi   = findViewById(R.id.btnJsonApi);
        ImageView btnMovieDb   = findViewById(R.id.btnMovieDb);

        // Tombol 1 → JsonParseActivity (monkey / data statis)
        btnJsonParse.setOnClickListener(v ->
                startActivity(new Intent(this, JsonParseActivity.class)));

        // Tombol 2 → JSONAPIActivity (data users dari API)
        btnJsonApi.setOnClickListener(v ->
                startActivity(new Intent(this, JSONAPIActivity.class)));

        // Tombol 3 → MovieDBActivity (film populer dari TMDB)
        btnMovieDb.setOnClickListener(v ->
                startActivity(new Intent(this, MovieDBActivity.class)));
    }
}
