package com.example.allexampleapp;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TambahBiodata28 extends AppCompatActivity {

    private DatabaseHelper28 dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        dbHelper = new DatabaseHelper28(this);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.parseColor("#FFFDE7"));

        // Judul
        TextView tvJudul = new TextView(this);
        tvJudul.setText("Form Biodata Baru");
        tvJudul.setTextSize(24);
        tvJudul.setTextColor(Color.parseColor("#1B5E20"));
        tvJudul.setPadding(0, 0, 0, 24);
        layout.addView(tvJudul);

        // Input Nama
        EditText etNama = new EditText(this);
        etNama.setHint("Nama");
        layout.addView(etNama);

        // Input Tanggal Lahir
        EditText etTanggal = new EditText(this);
        etTanggal.setHint("Tanggal Lahir");
        layout.addView(etTanggal);

        // Input Jenis Kelamin
        EditText etJK = new EditText(this);
        etJK.setHint("Jenis Kelamin");
        layout.addView(etJK);

        // Input Alamat
        EditText etAlamat = new EditText(this);
        etAlamat.setHint("Alamat");
        layout.addView(etAlamat);

        // Layout horizontal untuk tombol
        LinearLayout tombolLayout = new LinearLayout(this);
        tombolLayout.setOrientation(LinearLayout.HORIZONTAL);
        tombolLayout.setPadding(0, 24, 0, 0);
        tombolLayout.setWeightSum(2);

        // Tombol Simpan
        Button btnSimpan = new Button(this);
        btnSimpan.setText("SIMPAN");
        btnSimpan.setBackgroundColor(Color.parseColor("#4CAF50"));
        btnSimpan.setTextColor(Color.WHITE);
        LinearLayout.LayoutParams paramsSimpan = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        paramsSimpan.setMargins(0,0,16,0); // jarak kanan
        btnSimpan.setLayoutParams(paramsSimpan);
        tombolLayout.addView(btnSimpan);

        // Tombol Kembali
        Button btnKembali = new Button(this);
        btnKembali.setText("KEMBALI");
        btnKembali.setBackgroundColor(Color.parseColor("#4CAF50"));
        btnKembali.setTextColor(Color.WHITE);
        LinearLayout.LayoutParams paramsKembali = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        btnKembali.setLayoutParams(paramsKembali);
        tombolLayout.addView(btnKembali);

        layout.addView(tombolLayout);

        setContentView(layout);

        // Tombol Simpan
        btnSimpan.setOnClickListener(v -> {
            String nama = etNama.getText().toString();
            String tanggal = etTanggal.getText().toString();
            String jk = etJK.getText().toString();
            String alamat = etAlamat.getText().toString();

            if (nama.isEmpty() || tanggal.isEmpty() || jk.isEmpty() || alamat.isEmpty()) {
                Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show();
                return;
            }

            SQLiteDatabase db = dbHelper.getWritableDatabase();
            ContentValues values = new ContentValues();
            values.put("nama", nama);
            values.put("tanggal_lahir", tanggal);
            values.put("jenis_kelamin", jk);
            values.put("alamat", alamat);
            db.insert("biodata", null, values);

            ImplementasiSQLiteActivity.ma.refreshList();
            Toast.makeText(this, "Biodata berhasil ditambahkan", Toast.LENGTH_SHORT).show();
            finish();
        });

        // Tombol Kembali
        btnKembali.setOnClickListener(v -> finish());
    }
}
