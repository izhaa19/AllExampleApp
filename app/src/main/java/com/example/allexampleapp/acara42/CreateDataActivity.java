package com.example.allexampleapp.acara42;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

// Import utilitas dari package lain yang Anda gunakan
import com.example.allexampleapp.R;
import com.example.allexampleapp.acara44.ApiClient;
import com.example.allexampleapp.acara44.UserResponse;
import com.example.allexampleapp.acara42.MenuKopiApiInterface;
import com.example.allexampleapp.acara42.MenuKopiDataActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CreateDataActivity extends AppCompatActivity {

    private static final String TAG = "ACARA42_CREATE_KOPI";

    // Deklarasi Variabel UI (Mengatasi Cannot resolve symbol)
    private EditText edtNama, edtVarian, edtStok;
    private Button btnSimpan, btnLihatMenu; // btnLihatMenu adalah tombol baru
    private ImageView imgPlaceholder;

    private MenuKopiApiInterface apiInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Pastikan layout Anda bernama R.layout.acara42_activity_create
        setContentView(R.layout.acara42_activity_create);

        // Inisialisasi UI (Sesuai dengan ID di acara42_activity_create.xml)
        // Pastikan ID ini benar di file XML Anda!
        edtNama = findViewById(R.id.edt_nama_baru);
        edtVarian = findViewById(R.id.edt_harga_produk);
        edtStok = findViewById(R.id.edt_stok_produk);
        btnSimpan = findViewById(R.id.btn_simpan);
        btnLihatMenu = findViewById(R.id.btn_lihat_menu); // Inisialisasi tombol baru
        imgPlaceholder = findViewById(R.id.img_produk_placeholder);

        apiInterface = ApiClient.getClient().create(MenuKopiApiInterface.class);

        // 1. Action Simpan Data
        btnSimpan.setOnClickListener(v -> {
            insertData();
        });

        // 2. Action Lihat Menu Kopi (BARU: Langsung pindah ke dashboard)
        btnLihatMenu.setOnClickListener(v -> {
            Intent intent = new Intent(CreateDataActivity.this, MenuKopiDataActivity.class);
            startActivity(intent);
        });

        // ... (OnClickListener untuk imgPlaceholder) ...
    }

    private void insertData() {
        String namaKopi = edtNama.getText().toString().trim();
        String varianKopi = edtVarian.getText().toString().trim();
        String stokKopi = edtStok.getText().toString().trim();

        if (namaKopi.isEmpty() || varianKopi.isEmpty() || stokKopi.isEmpty()) {
            Toast.makeText(this, "Nama Menu, Varian, dan Stok harus diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Panggilan ke insert_menu.php menggunakan Retrofit
        apiInterface.createUser(namaKopi, varianKopi, stokKopi).enqueue(new Callback<UserResponse>() {
            @Override
            public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
                if (response.body() != null && response.body().isSuccess()) {

                    Toast.makeText(CreateDataActivity.this, "Berhasil menambahkan Menu Kopi!", Toast.LENGTH_LONG).show();

                    // Navigasi ke Dashboard Menu Kopi setelah berhasil simpan
                    Intent intent = new Intent(CreateDataActivity.this, MenuKopiDataActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();

                } else {
                    String msg = response.body() != null ? response.body().getMessage() : "Gagal menyimpan data Kopi (Respons tidak valid).";
                    Toast.makeText(CreateDataActivity.this, "Gagal: " + msg, Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Insert Kopi Gagal: " + msg);
                }
            }

            @Override
            public void onFailure(Call<UserResponse> call, Throwable t) {
                Log.e(TAG, "Error Insert Data Kopi: " + t.getMessage(), t);
                Toast.makeText(CreateDataActivity.this, "Error: Cek koneksi atau endpoint server.", Toast.LENGTH_LONG).show();
            }
        });
    }
}