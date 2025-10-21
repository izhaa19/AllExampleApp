package com.example.allexampleapp.acara31;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.allexampleapp.R;

public class RegisterActivity extends AppCompatActivity {

    EditText edtUsername, edtPassword;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String user = edtUsername.getText().toString();
            String pass = edtPassword.getText().toString();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Username & Password tidak boleh kosong", Toast.LENGTH_SHORT).show();
            } else {
                Preferences.setUser(this, user, pass);
                Toast.makeText(this, "Registrasi berhasil!", Toast.LENGTH_SHORT).show();

                // Setelah register, pindah ke login
                startActivity(new Intent(this, LoginActivity.class));
                finish();
            }
        });
    }
}
