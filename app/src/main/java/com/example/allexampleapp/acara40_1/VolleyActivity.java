package com.example.allexampleapp.acara40_1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

public class VolleyActivity extends AppCompatActivity {
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        tvResult = new TextView(this);
        setContentView(tvResult);

        String url = "https://jsonplaceholder.typicode.com/posts/1";

        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> tvResult.setText("Volley Response:\n" + response),
                error -> tvResult.setText("Volley Error: " + error.getMessage()));

        queue.add(stringRequest);
    }
}
