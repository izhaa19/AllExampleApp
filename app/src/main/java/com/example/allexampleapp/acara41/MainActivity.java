package com.example.allexampleapp.acara41;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log; // Tambahkan ini
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.allexampleapp.R;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LOGIN_ACTIVITY"; // Tag untuk Logcat

    EditText txtEmail, txtPassword;
    Button btnLogin;
    TextView btnRegister;
    ApiInterface apiInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 🔹 Cek apakah user sudah login
        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        // Menggunakan nilai default -1 untuk membedakan dari ID 0 atau ID valid
        int userId = prefs.getInt("user_id", -1);

        if (userId != -1) {
            Log.d(TAG, "User ID " + userId + " ditemukan. Melanjutkan ke Dashboard.");
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.acara41_activitylogin);

        txtEmail = findViewById(R.id.txtEmail);
        txtPassword = findViewById(R.id.txtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        // 🔹 Tombol Login
        btnLogin.setOnClickListener(v -> {
            String email = txtEmail.getText().toString().trim();
            String password = txtPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Email dan password wajib diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            Log.d(TAG, "Mencoba Login untuk Email: " + email);

            Call<UserResponse> call = apiInterface.loginUser(email, password);
            call.enqueue(new Callback<UserResponse>() {
                @Override
                public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {

                    // 1. Cek respons HTTP Body secara keseluruhan
                    if (response.body() == null) {
                        Log.e(TAG, "Respons Body NULL. Status Code: " + response.code());
                        Toast.makeText(MainActivity.this, "Gagal mendapatkan respons dari server.", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // 2. Cek status sukses dari respons (isSuccess() berasal dari JSON key 'success')
                    if (response.body().isSuccess()) {

                        // 3. Ambil objek User dan LINDUNGI DARI NullPointerException
                        User user = response.body().getUser();

                        // Perbaikan KRUSIAL: Mencegah crash jika objek 'user' dari server NULL
                        if (user == null) {
                            Log.e(TAG, "Login Sukses, tapi Objek User NULL!");
                            Toast.makeText(MainActivity.this, "Login Sukses, tapi data user tidak lengkap.", Toast.LENGTH_LONG).show();
                            // Hentikan proses jika data user tidak ada
                            return;
                        }

                        // Semua aman, lanjutkan proses penyimpanan data user
                        int userId = user.getId();
                        String userNama = user.getNama();
                        String userEmail = user.getEmail();

                        Log.d(TAG, "Login Sukses. User ID: " + userId);

                        // 🔹 Simpan data user ke SharedPreferences
                        SharedPreferences.Editor editor = getSharedPreferences("user_prefs", MODE_PRIVATE).edit();
                        editor.putInt("user_id", userId);
                        editor.putString("user_nama", userNama);
                        editor.putString("user_email", userEmail);
                        editor.apply();

                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();

                        startActivity(new Intent(MainActivity.this, DashboardActivity.class));
                        finish();

                    } else {
                        // Login gagal karena email/password salah (message dari PHP)
                        Log.w(TAG, "Login Gagal. Pesan Server: " + response.body().getMessage());
                        Toast.makeText(MainActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<UserResponse> call, Throwable t) {
                    // Masalah koneksi jaringan
                    Log.e(TAG, "Koneksi Gagal: " + t.getMessage(), t);
                    Toast.makeText(MainActivity.this, "Koneksi Error: Cek internet atau URL.", Toast.LENGTH_LONG).show();
                }
            });
        });

        // 🔹 Link Register
        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
        });
    }
}