package com.example.allexampleapp;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MaterialDesignActivity extends AppCompatActivity {

    MaterialButton textButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.materialdesign_layout); // pastikan nama file XML sama

        // Hubungkan komponen
        textButton = findViewById(R.id.text_button);

        // Event klik tombol
        textButton.setOnClickListener(v -> {
            Toast.makeText(this, "Tombol TEXT BUTTON ditekan", Toast.LENGTH_SHORT).show();
        });
    }
}
