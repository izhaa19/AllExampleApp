package com.example.allexampleapp.acara41;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.allexampleapp.R;

public class DashboardActivity extends AppCompatActivity {

    TextView txtWelcome, txtEmail;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara41_activitydashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        txtEmail = findViewById(R.id.txtEmail);
        btnLogout = findViewById(R.id.btnLogout);

        // Ambil data user dari SharedPreferences
        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        String userNama = prefs.getString("user_nama", "User");
        String userEmail = prefs.getString("user_email", "email@example.com");

        // Tampilkan data user
        txtWelcome.setText("Selamat datang, " + userNama + "!");
        txtEmail.setText("Email: " + userEmail);

        // Tombol Logout
        btnLogout.setOnClickListener(v -> {
            prefs.edit().clear().apply(); // Hapus semua data SharedPreferences
            startActivity(new Intent(DashboardActivity.this, MainActivity.class));
            finish(); // Supaya tidak kembali ke dashboard dengan back button
        });
    }
}
