package com.example.allexampleapp.acara35;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.allexampleapp.R;
public class ProximitySensorActivity extends AppCompatActivity implements SensorEventListener {
    private SensorManager sensorManager;
    private Sensor proximitySensor;
    private TextView txtProximity;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara35_activity_proximity_sensor);
        txtProximity = findViewById(R.id.txtProximity);
        // Inisialisasi sensor manager dan sensor proximity
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);
        proximitySensor = sensorManager.getDefaultSensor(Sensor.TYPE_PROXIMITY);
    }
    @Override
    protected void onResume() {
        super.onResume();
        if (proximitySensor != null) {
            sensorManager.registerListener(this, proximitySensor, SensorManager.SENSOR_DELAY_NORMAL);
        } else {
            txtProximity.setText("Sensor proximity tidak tersedia di perangkat ini.");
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
        txtProximity.setText("Jarak: " + value + " cm");
    }
    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Tidak dipakai
    }
}
