package com.example.allexampleapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class FragmentExampleActivity extends AppCompatActivity {

    private LinearLayout layoutFirstFragment, layoutSecondFragment;
    private Button btnFirstFragment, btnSecondFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_layout); // pakai layout gabungan

        btnFirstFragment = findViewById(R.id.btnFirstFragment);
        btnSecondFragment = findViewById(R.id.btnSecondFragment);

        layoutFirstFragment = findViewById(R.id.layoutFirstFragment);
        layoutSecondFragment = findViewById(R.id.layoutSecondFragment);

        // Awalnya semua fragment hidden (area kosong)
        layoutFirstFragment.setVisibility(View.GONE);
        layoutSecondFragment.setVisibility(View.GONE);

        btnFirstFragment.setOnClickListener(v -> showFirstFragment());
        btnSecondFragment.setOnClickListener(v -> showSecondFragment());
    }

    private void showFirstFragment() {
        layoutFirstFragment.setVisibility(View.VISIBLE);
        layoutSecondFragment.setVisibility(View.GONE);
    }

    private void showSecondFragment() {
        layoutFirstFragment.setVisibility(View.GONE);
        layoutSecondFragment.setVisibility(View.VISIBLE);
    }
}
