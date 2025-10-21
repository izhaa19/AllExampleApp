package com.example.allexampleapp.acara42;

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
import com.example.allexampleapp.R;
// Import Model dan Adapter yang baru dibuat
import com.example.allexampleapp.acara42.MenuKopi;
import com.example.allexampleapp.acara42.MenuKopiAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class MenuKopiDataActivity extends AppCompatActivity {

    private static final String TAG = "MENU_KOPI_DASHBOARD";

    private RecyclerView recyclerMenu;
    private ArrayList<MenuKopi> menuList;
    private MenuKopiAdapter adapter;

    // URL DIKOREKSI: Menggunakan endpoint READ Menu Kopi yang baru
    private final String URL = "http://projectumkm.atwebpages.com/get_menus.php"; //

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Gunakan layout Anda (asumsi sama dengan acara44 atau baru)
        setContentView(R.layout.acara44_activity_get);

        // KOREKSI JUDUL BARU: Ubah tampilan judul dari "Daftar Pengguna" menjadi "Daftar Menu Kopi"
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Daftar Menu Kopi");
        }

        recyclerMenu = findViewById(R.id.recyclerUsers); // Asumsi ID RecyclerView sama
        recyclerMenu.setLayoutManager(new LinearLayoutManager(this));

        menuList = new ArrayList<>();
        adapter = new MenuKopiAdapter(this, menuList);
        recyclerMenu.setAdapter(adapter);

        loadMenus();
    }

    private void loadMenus() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, URL, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        menuList.clear();
                        try {
                            if (response.getBoolean("success")) {
                                JSONArray jsonArray = response.getJSONArray("data");

                                for(int i = 0; i < jsonArray.length(); i++){
                                    JSONObject obj = jsonArray.getJSONObject(i);

                                    // PARSING DIKOREKSI: Membaca 'harga' dan 'stok' dari tabel menus
                                    String id = obj.getString("id");
                                    String nama = obj.getString("nama");
                                    String harga = obj.getString("harga");
                                    String stok = obj.getString("stok");

                                    menuList.add(new MenuKopi(id, nama, harga, stok));
                                }

                                adapter.notifyDataSetChanged();
                            } else {
                                Toast.makeText(MenuKopiDataActivity.this, response.optString("message"), Toast.LENGTH_LONG).show();
                            }

                        } catch (JSONException e){
                            Log.e(TAG, "Parsing JSON Gagal: " + e.getMessage(), e);
                        }
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e(TAG, "Load error: " + error.getMessage(), error);
            }
        });

        queue.add(request);
    }
}