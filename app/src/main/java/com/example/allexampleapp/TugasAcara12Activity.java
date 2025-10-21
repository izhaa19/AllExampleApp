package com.example.allexampleapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TugasAcara12Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.tugas12_layout);

        // Tombol makanan
        findViewById(R.id.btnNasiGoreng).setOnClickListener(v ->
                Toast.makeText(this, "Kamu memilih Nasi Goreng!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnMieGoreng).setOnClickListener(v ->
                Toast.makeText(this, "Kamu memilih Mie Goreng!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnMieRebus).setOnClickListener(v ->
                Toast.makeText(this, "Kamu memilih Mie Rebus!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnSateAyam).setOnClickListener(v ->
                Toast.makeText(this, "Kamu memilih Sate Ayam!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnNasiSoto).setOnClickListener(v ->
                Toast.makeText(this, "Kamu memilih Nasi Soto!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnNasiRawon).setOnClickListener(v ->
                Toast.makeText(this, "Kamu memilih Nasi Rawon!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnNasiPadang).setOnClickListener(v ->
                Toast.makeText(this, "Kamu memilih Nasi Padang!", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnMieAyam).setOnClickListener(v ->
                Toast.makeText(this, "Kamu memilih Mie Ayam!", Toast.LENGTH_SHORT).show()
        );
    }
}
