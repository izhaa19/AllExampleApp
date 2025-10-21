package com.example.allexampleapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ListViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.listview_layout);

        // TextView judul
        TextView title = findViewById(R.id.listview_title);
        title.setText(R.string.listview_title);

        // ListView
        ListView listView = findViewById(R.id.idListView);

        // Ambil array dari resources
        String[] countries = getResources().getStringArray(R.array.countries_array);

        // Set ArrayAdapter ke ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                countries
        );

        listView.setAdapter(adapter);
    }
}
