package com.example.allexampleapp.acara43;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.allexampleapp.R;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GetDataActivity extends AppCompatActivity {

    Button btnLoadUsers;
    TextView txtResult;
    ApiInterface apiInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara43_activity_getdata);

        btnLoadUsers = findViewById(R.id.btnLoadUsers);
        txtResult = findViewById(R.id.txtResult);

        // Asumsi ApiClient dan ApiInterface sudah didefinisikan
        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        btnLoadUsers.setOnClickListener(v -> loadUsers());
    }

    private void loadUsers() {
        // 💡 PERBAIKAN: Gunakan UsersResponse, BUKAN List<User>
        Call<UsersResponse> call = apiInterface.getUsers();

        call.enqueue(new Callback<UsersResponse>() {
            @Override
            public void onResponse(Call<UsersResponse> call, Response<UsersResponse> response) {

                // 1. Cek respons sukses HTTP dan body tidak null
                if (response.isSuccessful() && response.body() != null) {

                    UsersResponse usersResponse = response.body();

                    // 2. Cek status 'success' dari JSON
                    if (usersResponse.isSuccess()) {

                        // 3. Ambil data list user dari model pembungkus
                        List<User> userList = usersResponse.getData();

                        // Cek apakah list data user tidak null atau kosong
                        if (userList != null && !userList.isEmpty()) {
                            StringBuilder sb = new StringBuilder();
                            for (User user : userList) {
                                sb.append("ID: ").append(user.getId())
                                        .append("\nNama: ").append(user.getNama())
                                        .append("\nEmail: ").append(user.getEmail())
                                        .append("\n\n");
                            }
                            txtResult.setText(sb.toString());
                        } else {
                            txtResult.setText("Tidak ada data pengguna ditemukan.");
                        }
                    } else {
                        // Jika success=false di JSON
                        Toast.makeText(GetDataActivity.this, "Gagal memuat data: " + usersResponse.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // Respons HTTP 4xx/5xx atau body null
                    Toast.makeText(GetDataActivity.this, "Gagal menerima respons dari server.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<UsersResponse> call, Throwable t) {
                // Masalah koneksi
                Toast.makeText(GetDataActivity.this, "Error koneksi: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}