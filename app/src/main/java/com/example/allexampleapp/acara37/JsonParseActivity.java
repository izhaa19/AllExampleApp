package com.example.allexampleapp.acara37;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.example.allexampleapp.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class JsonParseActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> dataList = new ArrayList<>();

    // JSON string hardcode
    String jsonString = "{ \"anggota\":[" +
            "{\"nama\":\"Monkey D. Luffy\",\"jabatan\":\"Leader\",\"asal\":\"East Blue\"}," +
            "{\"nama\":\"Roronoa Zoro\",\"jabatan\":\"Swordsman\",\"asal\":\"East Blue\"}," +
            "{\"nama\":\"Nami\",\"jabatan\":\"Navigator\",\"asal\":\"East Blue\"}" +
            "]}";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara37_jsonparseactivity);

        listView = findViewById(R.id.listView);

        parseJSON();
    }

    private void parseJSON() {
        try {
            JSONObject jsonObject = new JSONObject(jsonString);
            JSONArray anggotaArray = jsonObject.getJSONArray("anggota");

            for (int i = 0; i < anggotaArray.length(); i++) {
                JSONObject obj = anggotaArray.getJSONObject(i);

                String nama = obj.getString("nama");
                String jabatan = obj.getString("jabatan");
                String asal = obj.getString("asal");

                dataList.add(nama + " - " + jabatan + " (" + asal + ")");
            }

            // tampilkan ke ListView
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    dataList
            );
            listView.setAdapter(adapter);

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
