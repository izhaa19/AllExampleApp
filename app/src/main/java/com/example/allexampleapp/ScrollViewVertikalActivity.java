package com.example.allexampleapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ScrollViewVertikalActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.scrollview_vertikal); // pastikan nama file XML sama

        // Menghubungkan semua tombol (Button One sampai Button Nine)
        int[] buttonIds = {
                R.id.button1, R.id.button2, R.id.button3,
                R.id.button4, R.id.button5, R.id.button6,
                R.id.button7, R.id.button8, R.id.button9
        };

        // Loop untuk set OnClickListener ke setiap tombol
        for (int i = 0; i < buttonIds.length; i++) {
            Button btn = findViewById(buttonIds[i]);
            final int index = i + 1;
            btn.setOnClickListener(v ->
                    Toast.makeText(this, "Button " + index + " ditekan", Toast.LENGTH_SHORT).show()
            );
        }
    }
}
