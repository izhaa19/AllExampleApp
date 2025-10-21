package com.example.allexampleapp.acara36;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.example.allexampleapp.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara36_activitymain);

        // Tombol ke All Sensors
        LinearLayout btnAllSensors = findViewById(R.id.btnAllSensors);
        btnAllSensors.setOnClickListener(v -> {
            startActivity(new Intent(this, AllSensorActivity.class));
        });

        // Tombol ke Light Sensor
        LinearLayout btnLightSensor = findViewById(R.id.btnLightSensor);
        btnLightSensor.setOnClickListener(v -> {
            startActivity(new Intent(this, LightSensorActivity.class));
        });

        // Tombol ke Proximity Sensor
        LinearLayout btnProximitySensor = findViewById(R.id.btnProximitySensor);
        btnProximitySensor.setOnClickListener(v -> {
            startActivity(new Intent(this, ProximitySensorActivity.class));
        });

        // Tombol ke Sound Sensor
        LinearLayout btnSoundSensor = findViewById(R.id.btnSoundSensor);
        btnSoundSensor.setOnClickListener(v -> {
            startActivity(new Intent(this, SoundSensorActivity.class));
        });

        // Tombol ke Compass Sensor
        LinearLayout btnCompassSensor = findViewById(R.id.btnCompassSensor);
        btnCompassSensor.setOnClickListener(v -> {
            startActivity(new Intent(this, KompasSensorActivity.class));
        });
    }
}
