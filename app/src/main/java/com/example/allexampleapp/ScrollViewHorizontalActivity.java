package com.example.allexampleapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ScrollViewHorizontalActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.scrollview_horizontal); // Pastikan XML ini namanya activity_horizontal_scroll.xml

        // Daftar tombol
        int[] buttonIds = {
                R.id.button1, R.id.button2, R.id.button3,
                R.id.button4, R.id.button5, R.id.button6,
                R.id.button7, R.id.button8, R.id.button9
        };

        for (int i = 0; i < buttonIds.length; i++) {
            Button btn = findViewById(buttonIds[i]);
            int finalI = i + 1; // nomor tombol
            btn.setOnClickListener(v ->
                    Toast.makeText(ScrollViewHorizontalActivity.this,
                            "Tombol " + finalI + " ditekan",
                            Toast.LENGTH_SHORT).show()
            );
        }
    }
}
