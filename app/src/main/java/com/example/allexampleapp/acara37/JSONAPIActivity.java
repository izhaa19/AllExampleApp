package com.example.allexampleapp.acara37;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import com.example.allexampleapp.R;

public class JSONAPIActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara37_jsonapiactivity);

        TextView txtJsonArray = findViewById(R.id.txtJsonArray);
        txtJsonArray.setText("data dari JSON API akan tampil disini");
    }
}
