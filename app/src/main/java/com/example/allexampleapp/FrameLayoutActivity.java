package com.example.allexampleapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FrameLayoutActivity extends AppCompatActivity {

    Button buttonFrame;
    ImageView imageViewFrame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.frame_layout); // pastikan nama file xml = frame_layout.xml

        // Hubungkan dengan komponen XML
        buttonFrame = findViewById(R.id.buttonFrame);
        imageViewFrame = findViewById(R.id.imageViewFrame);

        // Event klik tombol
        buttonFrame.setOnClickListener(v ->
                Toast.makeText(FrameLayoutActivity.this,
                        "Tombol Frame Layout ditekan!",
                        Toast.LENGTH_SHORT).show()
        );
    }
}
