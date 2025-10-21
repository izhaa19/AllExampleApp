package com.example.allexampleapp.acara44;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import android.util.Log;

import com.example.allexampleapp.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UpdateDeleteActivity extends AppCompatActivity {

    private static final String TAG = "CRUD_ACTIVITY";

    private ListView listUsers;
    // HAPUS: edtStok di sini
    private EditText edtId, edtNama, edtEmail;
    private Button btnUpdate, btnDelete;
    private ApiInterface apiInterface;

    private List<User> userList = new ArrayList<>();
    private ArrayList<String> userDisplay = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara44_activity_update_delete);

        listUsers = findViewById(R.id.listUsers);
        edtId = findViewById(R.id.edtId);
        edtNama = findViewById(R.id.edtNama);
        edtEmail = findViewById(R.id.edtEmail);
        // HAPUS: edtStok = findViewById(R.id.edtStok);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        edtId.setEnabled(false);

        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, userDisplay);
        listUsers.setAdapter(adapter);

        loadUsers();

        // ------------------ Logika Klik ListView ------------------
        listUsers.setOnItemClickListener((parent, view, position, id) -> {
            User user = userList.get(position);
            edtId.setText(String.valueOf(user.getId()));

            // KOREKSI: Gunakan Getter lama (getNama, getEmail)
            edtNama.setText(user.getNama());
            edtEmail.setText(user.getEmail());
            // HAPUS: edtStok.setText(user.getStok());
        });

        // ------------------ Logika Tombol Update ------------------
        btnUpdate.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();
            String nama = edtNama.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            // HAPUS: String stok = edtStok.getText().toString().trim();

            if (id.isEmpty() || nama.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            // KOREKSI: Panggil updateUser dengan TIGA parameter (sesuai data Pengguna)
            apiInterface.updateUser(id, nama, email).enqueue(new Callback<UserResponse>() {
                @Override
                public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
                    if (response.body() != null && response.body().isSuccess()) {
                        Toast.makeText(UpdateDeleteActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        loadUsers();
                    } else {
                        String msg = response.body() != null ? response.body().getMessage() : "Update gagal (Respons tidak valid).";
                        Toast.makeText(UpdateDeleteActivity.this, msg, Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<UserResponse> call, Throwable t) {
                    Toast.makeText(UpdateDeleteActivity.this, "Error Update: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });

        // ------------------ Logika Tombol Delete ------------------
        btnDelete.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();

            if (id.isEmpty()) {
                Toast.makeText(this, "Pilih user yang ingin dihapus!", Toast.LENGTH_SHORT).show();
                return;
            }

            apiInterface.deleteUser(id).enqueue(new Callback<UserResponse>() {
                @Override
                public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
                    if (response.body() != null && response.body().isSuccess()) {
                        Toast.makeText(UpdateDeleteActivity.this, response.body().getMessage(), Toast.LENGTH_SHORT).show();
                        edtId.setText("");
                        edtNama.setText("");
                        edtEmail.setText("");
                        // HAPUS: edtStok.setText("");
                        loadUsers();
                    } else {
                        String msg = response.body() != null ? response.body().getMessage() : "Delete gagal (Respons tidak valid).";
                        Toast.makeText(UpdateDeleteActivity.this, msg, Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<UserResponse> call, Throwable t) {
                    Toast.makeText(UpdateDeleteActivity.this, "Error Delete: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void loadUsers() {
        apiInterface.getUsers().enqueue(new Callback<UsersResponse>() {
            @Override
            public void onResponse(Call<UsersResponse> call, Response<UsersResponse> response) {

                if (response.body() != null && response.body().isSuccess()) {

                    List<User> tempList = response.body().getData();

                    if (tempList != null) {
                        userList.clear();
                        userDisplay.clear();
                        userList.addAll(tempList);

                        for (User u : userList) {
                            // KOREKSI: Tampilan di ListView kembali ke 3 data
                            userDisplay.add(u.getId() + " | " + u.getNama() + " | " + u.getEmail());
                        }
                        adapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(UpdateDeleteActivity.this, "Data dari server kosong.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(UpdateDeleteActivity.this, "Gagal memuat data pengguna.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<UsersResponse> call, Throwable t) {
                Toast.makeText(UpdateDeleteActivity.this, "Error Load Data: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}