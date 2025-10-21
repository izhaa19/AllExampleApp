package com.example.allexampleapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TableLayoutActivity extends AppCompatActivity {

    EditText screenNameEditText, passwordEditText;
    Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.table_layout); // pastikan nama file XML sama

        // Hubungkan komponen XML
        screenNameEditText = findViewById(R.id.screenName);
        passwordEditText = findViewById(R.id.password);
        saveButton = findViewById(R.id.save);

        // Event tombol submit
        saveButton.setOnClickListener(v -> {
            String username = screenNameEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            if(username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Username atau Password tidak boleh kosong", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Username: " + username + "\nPassword: " + password,
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
