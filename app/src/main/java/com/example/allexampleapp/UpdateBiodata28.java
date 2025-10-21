package com.example.allexampleapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;
import android.database.Cursor;
import android.view.Gravity;
import androidx.appcompat.app.AppCompatActivity;

public class UpdateBiodata28 extends AppCompatActivity {

    private DatabaseHelper28 dbHelper;
    private String originalNama;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        dbHelper = new DatabaseHelper28(this);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32,32,32,32);
        layout.setBackgroundColor(Color.parseColor("#FFFDE7"));

        // Judul
        TextView tvJudul = new TextView(this);
        tvJudul.setText("Update Biodata");
        tvJudul.setTextSize(24);
        tvJudul.setTextColor(Color.parseColor("#1B5E20"));
        tvJudul.setPadding(0,0,0,24);
        layout.addView(tvJudul);

        // EditText
        EditText etNama = new EditText(this);
        etNama.setHint("Nama");
        layout.addView(etNama);

        EditText etTanggal = new EditText(this);
        etTanggal.setHint("Tanggal Lahir");
        layout.addView(etTanggal);

        EditText etJK = new EditText(this);
        etJK.setHint("Jenis Kelamin");
        layout.addView(etJK);

        EditText etAlamat = new EditText(this);
        etAlamat.setHint("Alamat");
        layout.addView(etAlamat);

        // Layout horizontal untuk tombol
        LinearLayout tombolLayout = new LinearLayout(this);
        tombolLayout.setOrientation(LinearLayout.HORIZONTAL);
        tombolLayout.setPadding(0,24,0,0);

        // Tombol UPDATE
        Button btnUpdate = new Button(this);
        btnUpdate.setText("UPDATE");
        btnUpdate.setBackgroundColor(Color.parseColor("#4CAF50"));
        btnUpdate.setTextColor(Color.WHITE);
        LinearLayout.LayoutParams lp1 = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        lp1.setMargins(0,0,16,0);
        btnUpdate.setLayoutParams(lp1);
        tombolLayout.addView(btnUpdate);

        // Tombol KEMBALI
        Button btnKembali = new Button(this);
        btnKembali.setText("KEMBALI");
        btnKembali.setBackgroundColor(Color.parseColor("#4CAF50"));
        btnKembali.setTextColor(Color.WHITE);
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        btnKembali.setLayoutParams(lp2);
        tombolLayout.addView(btnKembali);

        layout.addView(tombolLayout);
        setContentView(layout);

        // Ambil data lama
        originalNama = getIntent().getStringExtra("nama");
        if (originalNama != null) {
            Cursor cursor = dbHelper.getReadableDatabase().rawQuery(
                    "SELECT * FROM biodata WHERE nama = ?", new String[]{originalNama});
            if (cursor.moveToFirst()) {
                etNama.setText(cursor.getString(cursor.getColumnIndexOrThrow("nama")));
                etTanggal.setText(cursor.getString(cursor.getColumnIndexOrThrow("tanggal_lahir")));
                etJK.setText(cursor.getString(cursor.getColumnIndexOrThrow("jenis_kelamin")));
                etAlamat.setText(cursor.getString(cursor.getColumnIndexOrThrow("alamat")));
            }
            cursor.close();
        }

        btnUpdate.setOnClickListener(v -> {
            try {
                dbHelper.getWritableDatabase().execSQL(
                        "UPDATE biodata SET nama = ?, tanggal_lahir = ?, jenis_kelamin = ?, alamat = ? WHERE nama = ?",
                        new Object[]{etNama.getText().toString(), etTanggal.getText().toString(),
                                etJK.getText().toString(), etAlamat.getText().toString(), originalNama});
                Toast.makeText(this, "Biodata berhasil diupdate", Toast.LENGTH_SHORT).show();
                finish();
            } catch (Exception e) {
                Toast.makeText(this, "Gagal update: " + e.getMessage(), Toast.LENGTH_LONG).show();
            }
        });

        btnKembali.setOnClickListener(v -> finish());
    }
}
