package com.example.allexampleapp;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ImplementasiSQLiteActivity extends AppCompatActivity {
    String[] daftar;
    ListView listView;
    protected Cursor cursor;
    DatabaseHelper28 dbHelper;
    public static ImplementasiSQLiteActivity ma;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        dbHelper = new DatabaseHelper28(this);
        ma = this;

        // Layout utama
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.parseColor("#FFFDE7"));

        // Judul
        TextView tvJudul = new TextView(this);
        tvJudul.setText("CrudSqlite");
        tvJudul.setTextSize(24);
        tvJudul.setTextColor(Color.parseColor("#1B5E20"));
        tvJudul.setPadding(0, 0, 0, 24);
        layout.addView(tvJudul);

        // ListView
        listView = new ListView(this);
        LinearLayout.LayoutParams listParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0, 1f // weight 1 agar ListView menempati ruang kosong
        );
        layout.addView(listView, listParams);

        // Tombol Tambah di bawah
        Button btnTambah = new Button(this);
        btnTambah.setText("TAMBAH BIODATA");
        btnTambah.setBackgroundColor(Color.parseColor("#4CAF50"));
        btnTambah.setTextColor(Color.WHITE);
        layout.addView(btnTambah);

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(ImplementasiSQLiteActivity.this, TambahBiodata28.class);
            startActivity(intent);
        });

        setContentView(layout);

        refreshList();
    }

    public void refreshList() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        cursor = db.rawQuery("SELECT * FROM biodata", null);
        daftar = new String[cursor.getCount()];
        cursor.moveToFirst();
        for (int cc = 0; cc < cursor.getCount(); cc++) {
            cursor.moveToPosition(cc);
            daftar[cc] = cursor.getString(cursor.getColumnIndexOrThrow("nama")); // tampilkan nama
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, daftar);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            final String selection = daftar[position];
            final CharSequence[] dialogitem = {"Lihat Biodata", "Update Biodata", "Hapus Biodata"};
            AlertDialog.Builder builder = new AlertDialog.Builder(ImplementasiSQLiteActivity.this);
            builder.setTitle("Pilihan");
            builder.setItems(dialogitem, (DialogInterface dialog, int item) -> {
                switch (item) {
                    case 0:
                        Intent i = new Intent(getApplicationContext(), LihatBiodata28.class);
                        i.putExtra("nama", selection);
                        startActivity(i);
                        break;
                    case 1:
                        Intent in = new Intent(getApplicationContext(), UpdateBiodata28.class);
                        in.putExtra("nama", selection);
                        startActivity(in);
                        break;
                    case 2:
                        SQLiteDatabase db1 = dbHelper.getWritableDatabase();
                        db1.execSQL("DELETE FROM biodata WHERE nama = ?", new String[]{selection});
                        refreshList();
                        break;
                }
            });
            builder.create().show();
        });
    }
}
