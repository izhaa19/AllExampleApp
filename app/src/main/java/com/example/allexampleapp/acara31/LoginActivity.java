package com.example.allexampleapp.acara31;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.allexampleapp.R;

public class LoginActivity extends AppCompatActivity {

    EditText edtUsername, edtPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);

        Button btnToRegister = findViewById(R.id.btnToRegister);
        btnToRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });

        btnLogin.setOnClickListener(v -> {
            String user = edtUsername.getText().toString();
            String pass = edtPassword.getText().toString();

            if (user.equals(Preferences.getUserName(this)) &&
                    pass.equals(Preferences.getPassword(this))) {

                Preferences.setLogin(this, true);
                Toast.makeText(this, "Login berhasil, berhasil masuk!", Toast.LENGTH_SHORT).show();

                // Bisa diarahkan ke Activity lain, misalnya MainActivity
                startActivity(new Intent(this, com.example.allexampleapp.MainActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Username/Password salah, silahkan masukkan ulang", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
