package com.example.allexampleapp.acara38;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.allexampleapp.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class JSONAPIActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> userList;
    ArrayAdapter<String> adapter;

    // URL JSON API
    String url = "https://jsonplaceholder.typicode.com/users";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.acara38_activitymain);

        listView = findViewById(R.id.listViewUsers);
        userList = new ArrayList<>();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, userList);

        listView.setAdapter(adapter);

        loadJSON();
    }

    private void loadJSON() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);

                            String name = obj.getString("name");
                            String email = obj.getString("email");
                            String phone = obj.getString("phone");

                            String userData = "Name: " + name +
                                    "\nEmail: " + email +
                                    "\nPhone: " + phone;

                            userList.add(userData);
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    userList.add("Error: " + error.getMessage());
                    adapter.notifyDataSetChanged();
                });

        queue.add(request);
    }
}
