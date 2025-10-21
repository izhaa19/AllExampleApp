package com.example.allexampleapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.graphics.Color;
import android.widget.LinearLayout;
import android.view.View;
import android.database.Cursor;

public class LihatBiodata28 extends AppCompatActivity {

    private DatabaseHelper28 dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        dbHelper = new DatabaseHelper28(this);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.parseColor("#FFFDE7"));

        TextView tvJudul = new TextView(this);
        tvJudul.setText("Lihat Biodata");
        tvJudul.setTextSize(24);
        tvJudul.setTextColor(Color.parseColor("#1B5E20"));
        tvJudul.setPadding(0,0,0,24); // tetap beri padding bawah
        layout.addView(tvJudul);

        // Ambil nama dari Intent
        String nama = getIntent().getStringExtra("nama");

        // Query database
        Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                "SELECT * FROM biodata WHERE nama = ?", new String[]{nama});
        String tanggal = "", jk = "", alamat = "";
        if (cursor.moveToFirst()) {
            tanggal = cursor.getString(cursor.getColumnIndexOrThrow("tanggal_lahir"));
            jk = cursor.getString(cursor.getColumnIndexOrThrow("jenis_kelamin"));
            alamat = cursor.getString(cursor.getColumnIndexOrThrow("alamat"));
        }
        cursor.close();

        // Nama
        TextView tvNama = new TextView(this);
        tvNama.setText("Nama: " + nama);
        tvNama.setTextSize(18);
        tvNama.setTextColor(Color.BLACK);
        tvNama.setPadding(0,0,0,16);
        layout.addView(tvNama);

        // Tanggal Lahir
        TextView tvTanggal = new TextView(this);
        tvTanggal.setText("Tanggal Lahir: " + tanggal);
        tvTanggal.setTextSize(18);
        tvTanggal.setTextColor(Color.BLACK);
        tvTanggal.setPadding(0,0,0,16);
        layout.addView(tvTanggal);

        // Jenis Kelamin
        TextView tvJK = new TextView(this);
        tvJK.setText("Jenis Kelamin: " + jk);
        tvJK.setTextSize(18);
        tvJK.setTextColor(Color.BLACK);
        tvJK.setPadding(0,0,0,16);
        layout.addView(tvJK);

        // Alamat
        TextView tvAlamat = new TextView(this);
        tvAlamat.setText("Alamat: " + alamat);
        tvAlamat.setTextSize(18);
        tvAlamat.setTextColor(Color.BLACK);
        tvAlamat.setPadding(0,0,0,16);
        layout.addView(tvAlamat);

        // Tombol Kembali
        Button btnKembali = new Button(this);
        btnKembali.setText("KEMBALI");
        btnKembali.setBackgroundColor(Color.parseColor("#4CAF50"));
        btnKembali.setTextColor(Color.WHITE);
        btnKembali.setPadding(0,16,0,16);
        btnKembali.setOnClickListener(v -> finish());
        layout.addView(btnKembali);

        setContentView(layout);
    }
}
