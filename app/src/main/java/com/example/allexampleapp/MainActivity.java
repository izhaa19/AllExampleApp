package com.example.allexampleapp;

// version: git-test-01 (perubahan ini hanya untuk mengetes Git, tidak memengaruhi program ini)

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import com.example.allexampleapp.acara38.JSONAPIActivity;
import com.example.allexampleapp.acara39.MovieDBActivity;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Tes perubahan Git - tidak memengaruhi fungsi aplikasi

        findViewById(R.id.btnLinearLayout).setOnClickListener(v ->
                startActivity(new Intent(this, LinearLayoutActivity.class)));

        findViewById(R.id.btnRelativeLayout).setOnClickListener(v ->
                startActivity(new Intent(this, RelativeLayoutActivity.class)));

        findViewById(R.id.btnConstraintLayout).setOnClickListener(v ->
                startActivity(new Intent(this, ConstraintLayoutActivity.class)));

        findViewById(R.id.btnFrameLayout).setOnClickListener(v ->
                startActivity(new Intent(this, FrameLayoutActivity.class)));

        findViewById(R.id.btnTableLayout).setOnClickListener(v ->
                startActivity(new Intent(this, TableLayoutActivity.class)));

        findViewById(R.id.btnMaterialDesign).setOnClickListener(v ->
                startActivity(new Intent(this, MaterialDesignActivity.class)));

        findViewById(R.id.btnScrollViewVertikal).setOnClickListener(v ->
                startActivity(new Intent(this, ScrollViewVertikalActivity.class)));

        findViewById(R.id.btnScrollViewHorizontal).setOnClickListener(v ->
                startActivity(new Intent(this, ScrollViewHorizontalActivity.class)));

        findViewById(R.id.btnTugas12).setOnClickListener(v ->
                startActivity(new Intent(this, TugasAcara12Activity.class)));

        findViewById(R.id.btnListView).setOnClickListener(v ->
                startActivity(new Intent(this, ListViewActivity.class)));

        findViewById(R.id.btnAutoComplete).setOnClickListener(v ->
                startActivity(new Intent(this, AutoCompleteTextViewActivity.class)));

        findViewById(R.id.btnFragmentExample).setOnClickListener(v ->
                startActivity(new Intent(this, FragmentExampleActivity.class)));

        findViewById(R.id.btnImpIntent).setOnClickListener(v ->
                startActivity(new Intent(this, ImpIntentAppActivity.class)));

        findViewById(R.id.btnExpIntent).setOnClickListener(v ->
                startActivity(new Intent(this, ExpIntentAppActivity.class)));

        findViewById(R.id.btnManagementFile).setOnClickListener(v ->
                startActivity(new Intent(this, ManagementFileActivity.class)));

        // Acara SQLite
        findViewById(R.id.btnImplementasiSQLite).setOnClickListener(v ->
                startActivity(new Intent(this, ImplementasiSQLiteActivity.class)));

        // Acara 30: Shared Preferences Demo
        findViewById(R.id.btnSharedPrefDemo).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara30.SharedPrefDemo.class)));

        // Acara 31: Shared Preferences Login
        findViewById(R.id.btnSharedPrefLogin).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara31.LoginActivity.class)));

        // Acara 33
        findViewById(R.id.btnGoogleMaps).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara33.MapsActivity.class)));

        // Acara 34
        findViewById(R.id.btnGoogleMaps34).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara34.MapActivity.class)));

        // ✅ Acara 35 (Sensor)
        findViewById(R.id.btnAcara35).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara35.MainActivity.class)));

        findViewById(R.id.btnAcara36).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara36.MainActivity.class)));

        findViewById(R.id.btnAcara37).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara37.MainActivity.class)));

        findViewById(R.id.btnAcara38).setOnClickListener(v ->
                startActivity(new Intent(this, JSONAPIActivity.class)));

        findViewById(R.id.btnAcara39).setOnClickListener(v ->
                startActivity(new Intent(this, MovieDBActivity.class)));

        findViewById(R.id.btnAcara40).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara40.MainActivity.class)));

        findViewById(R.id.btnAcara41).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara41.MainActivity.class)));

        findViewById(R.id.btnAcara42).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara42.CreateDataActivity.class)));

        findViewById(R.id.btnAcara43).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara43.GetDataActivity.class)));

        findViewById(R.id.btnAcara44).setOnClickListener(v ->
                startActivity(new Intent(this, com.example.allexampleapp.acara44.UpdateDeleteActivity.class)));

        // End of onCreate
    }
}
