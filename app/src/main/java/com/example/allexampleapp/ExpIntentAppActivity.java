package com.example.allexampleapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ExpIntentAppActivity extends AppCompatActivity {

    private LinearLayout inputLayout, resultLayout;
    private EditText edtNama;
    private Button btnSend;
    private TextView txtHello, txtSecond;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.expintentapp_layout);

        inputLayout = findViewById(R.id.input_layout);
        resultLayout = findViewById(R.id.result_layout);
        edtNama = findViewById(R.id.edt_nama);
        btnSend = findViewById(R.id.btn_send);
        txtHello = findViewById(R.id.txtHello);
        txtSecond = findViewById(R.id.txtSecond);

        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = edtNama.getText().toString().trim();
                if (!nama.isEmpty()) {
                    txtHello.setText("Hello, " + nama + "!");
                    // Sembunyikan input layout, tampilkan hasil
                    inputLayout.setVisibility(View.GONE);
                    resultLayout.setVisibility(View.VISIBLE);
                }
            }
        });
    }
}
