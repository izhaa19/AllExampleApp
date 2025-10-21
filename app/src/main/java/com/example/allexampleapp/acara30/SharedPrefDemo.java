package com.example.allexampleapp.acara30;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.allexampleapp.R;


public class SharedPrefDemo extends AppCompatActivity {

    EditText edtUsername;
    Button btnSave, btnShow;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shared_pref_demo);

        edtUsername = findViewById(R.id.edtUsername);
        btnSave = findViewById(R.id.btnSave);
        btnShow = findViewById(R.id.btnShow);
        txtResult = findViewById(R.id.txtResult);

        btnSave.setOnClickListener(v -> {
            String user = edtUsername.getText().toString();
            Preferences.setUserName(getApplicationContext(), user);
            Preferences.setLogin(getApplicationContext(), true);

            Toast.makeText(getApplicationContext(),
                    "Nama \"" + user + "\" berhasil disimpan!",
                    Toast.LENGTH_SHORT).show();
        });


        btnShow.setOnClickListener(v -> {
            String name = Preferences.getUserName(getApplicationContext());
            boolean isLogin = Preferences.getLogin(getApplicationContext());
            txtResult.setText("Nama: " + name + " | Status Login: " + isLogin);
        });
    }
}
