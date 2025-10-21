package com.example.allexampleapp.acara36;

import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.allexampleapp.R;

public class LightSensorActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager sensorManager;
    private Sensor lightSensor;
    private TextView txtLight;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara35_activity_light_sensor);

        txtLight = findViewById(R.id.txtLight);
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (lightSensor != null) {
            sensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }
    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }
    @Override
    public void onSensorChanged(SensorEvent event) {
        float value = event.values[0];

        String kondisi;
        if (value < 10) {
            kondisi = "Gelap";
        } else if (value < 100) {
            kondisi = "Remang-remang";
        } else if (value < 1000) {
            kondisi = "Cukup terang";
        } else {
            kondisi = "Sangat terang";
        }

        txtLight.setText("Intensitas Cahaya: " + value + " lx (" + kondisi + ")");

        // 🔽 Otomatis atur brightness HP
        if (Settings.System.canWrite(this)) {
            int brightness = (int) (Math.min(1f, value / 1000f) * 255); // normalisasi 0..255
            Settings.System.putInt(
                    getContentResolver(),
                    Settings.System.SCREEN_BRIGHTNESS,
                    brightness
            );
        } else {
            // minta izin WRITE_SETTINGS sekali saja
            Intent intent = new Intent(Settings.ACTION_MANAGE_WRITE_SETTINGS);
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivity(intent);
        }
    }
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) { }
}
