package com.example.allexampleapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class ManagementFileActivity extends AppCompatActivity {
    private static final int STORAGE_PERMISSION_CODE = 100;

    EditText editText;
    TextView showText;
    LinearLayout pageInput, pageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.managementfile_layout);

        editText = findViewById(R.id.editText2);
        showText = findViewById(R.id.getText);
        pageInput = findViewById(R.id.pageInput);
        pageView = findViewById(R.id.pageView);

        showInputPage();
    }

    // ==== Navigasi Halaman ====
    private void showInputPage() {
        pageInput.setVisibility(View.VISIBLE);
        pageView.setVisibility(View.GONE);
    }

    private void showViewPage() {
        pageInput.setVisibility(View.GONE);
        pageView.setVisibility(View.VISIBLE);
    }

    // ==== Fungsi tombol ====
    public void savePublic(View view) {
        String data = editText.getText().toString();

        // Cek izin dulu
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, STORAGE_PERMISSION_CODE);
            return;
        }

        // Simpan di folder Download
        File folder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        File myFile = new File(folder, "myData1.txt");
        writeData(myFile, data);
    }

    public void savePrivate(View view) {
        File folder = getExternalFilesDir("myAppData");
        File myFile = new File(folder, "myData2.txt");
        writeData(myFile, editText.getText().toString());
    }

    public void openViewPage(View view) {
        showViewPage();
    }

    public void backToInput(View view) {
        showInputPage();
    }

    public void getPublic(View view) {
        File folder = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        File myFile = new File(folder, "myData1.txt");
        String data = readData(myFile);
        showText.setText(data);
    }

    public void getPrivate(View view) {
        File folder = getExternalFilesDir("myAppData");
        File myFile = new File(folder, "myData2.txt");
        String data = readData(myFile);
        showText.setText(data);
    }

    // ==== Helper save lama ====
    private void writeData(File myFile, String data) {
        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(myFile);
            fileOutputStream.write(data.getBytes());
            Toast.makeText(this, "Data tersimpan di: " + myFile.getAbsolutePath(), Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Gagal menyimpan: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        } finally {
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private String readData(File myFile) {
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(myFile);
            StringBuilder buffer = new StringBuilder();
            int c;
            while ((c = fileInputStream.read()) != -1) {
                buffer.append((char) c);
            }
            return buffer.toString();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "File tidak ditemukan", Toast.LENGTH_SHORT).show();
        } finally {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return "";
    }

    // ==== Callback izin ====
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == STORAGE_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Izin diberikan, klik tombol lagi", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Izin ditolak!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
