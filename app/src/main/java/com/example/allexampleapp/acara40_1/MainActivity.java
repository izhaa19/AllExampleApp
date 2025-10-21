package com.example.allexampleapp.acara40_1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.example.allexampleapp.R;

public class MainActivity extends AppCompatActivity {

    ImageView imgRetrofit, imgVolley;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara40_2_activitymain);

        imgRetrofit = findViewById(R.id.imgRetrofit);
        imgVolley = findViewById(R.id.imgVolley);

        imgRetrofit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, RetrofitActivity.class);
                startActivity(i);
            }
        });

        imgVolley.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, VolleyActivity.class);
                startActivity(i);
            }
        });
    }
}
