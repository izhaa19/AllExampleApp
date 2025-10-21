package com.example.allexampleapp.acara44;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.allexampleapp.R; // Pastikan R mengarah ke res/layout/acara44_activity_get

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class GetDataActivity extends AppCompatActivity {

    private static final String TAG = "GET_DATA_ACTIVITY";

    private RecyclerView recyclerUsers;
    private ArrayList<User> userList;
    private UserAdapter adapter;

    // URL GET Users Anda
    private final String URL = "http://projectumkm.atwebpages.com/get_users.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara44_activity_get);

        recyclerUsers = findViewById(R.id.recyclerUsers);
        recyclerUsers.setLayoutManager(new LinearLayoutManager(this));

        userList = new ArrayList<>();

        adapter = new UserAdapter(this, userList);
        recyclerUsers.setAdapter(adapter);

        loadUsers();
    }

    private void loadUsers() {
        Log.d(TAG, "Mulai memuat pengguna dari URL: " + URL);
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, URL, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        userList.clear();
                        try {
                            boolean success = response.getBoolean("success");

                            if (success) {
                                JSONArray jsonArray = response.getJSONArray("data");

                                for(int i = 0; i < jsonArray.length(); i++){
                                    JSONObject obj = jsonArray.getJSONObject(i);

                                    // Membuat objek User dari data JSON
                                    String id = obj.getString("id");
                                    String nama = obj.getString("nama");
                                    String email = obj.getString("email");

                                    // PENTING: Panggil constructor HANYA dengan 3 parameter
                                    // Ini menyelesaikan error 'required: String,String,String but found 4'
                                    userList.add(new User(id, nama, email));
                                }

                                adapter.notifyDataSetChanged();
                                Log.d(TAG, "Data berhasil dimuat. Total pengguna: " + userList.size());

                            } else {
                                String message = response.optString("message", "Gagal memuat data pengguna.");
                                Log.w(TAG, "API success=false. Pesan: " + message);
                                Toast.makeText(GetDataActivity.this, message, Toast.LENGTH_LONG).show();
                            }

                        } catch (JSONException e){
                            Log.e(TAG, "Parsing JSON Gagal: " + e.getMessage(), e);
                            Toast.makeText(GetDataActivity.this, "Parsing error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                String errorMsg = error.getMessage() != null ? error.getMessage() : "Kesalahan koneksi tidak diketahui.";
                Log.e(TAG, "Load error: " + errorMsg, error);
                Toast.makeText(GetDataActivity.this, "Load error: Cek koneksi & URL Server", Toast.LENGTH_LONG).show();
            }
        });

        queue.add(request);
    }
}