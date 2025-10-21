package com.example.allexampleapp.acara35;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.allexampleapp.R;


public class MainActivity extends AppCompatActivity {
    private Button btnAll, btnLight, btnProximity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara35_activitymain); // ✅ sesuai nama xml kamu

        btnAll = findViewById(R.id.btnAllSensor);
        btnLight = findViewById(R.id.btnLightSensor);
        btnProximity = findViewById(R.id.btnProximitySensor);

        btnAll.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AllSensorActivity.class));
        });

        btnLight.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, LightSensorActivity.class));
        });

        btnProximity.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProximitySensorActivity.class));
        });
    }
}
