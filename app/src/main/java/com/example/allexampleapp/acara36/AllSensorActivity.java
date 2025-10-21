package com.example.allexampleapp.acara36;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import com.example.allexampleapp.R;


public class AllSensorActivity extends AppCompatActivity {
    private SensorManager sensorManager;
    private ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara35_activity_all_sensor);


        listView = findViewById(R.id.listSensor);
        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        List<Sensor> sensorList = sensorManager.getSensorList(Sensor.TYPE_ALL);
        List<String> listSensor = new ArrayList<>();

        for (Sensor s : sensorList) {
            listSensor.add(s.getName() + " - " + s.getType());
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listSensor
        );
        listView.setAdapter(adapter);
    }
}
