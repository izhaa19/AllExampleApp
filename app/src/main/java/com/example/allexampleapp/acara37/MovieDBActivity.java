package com.example.allexampleapp.acara37;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import com.example.allexampleapp.R;

public class MovieDBActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara37_moviedbactivity);

        TextView textView = findViewById(R.id.txtMovieDb);
        textView.setText("Daftar Movie dari MovieDB API akan muncul di sini...");
    }
}
