package com.example.allexampleapp;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import java.util.Calendar;

public class RelativeLayoutActivity extends Activity {

    EditText editTextDate;
    Button buttonGetDate;
    TextView textViewSelectedDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.relative_layout); // nama file XML layout kamu

        // Hubungkan komponen
        editTextDate = findViewById(R.id.editText1);
        buttonGetDate = findViewById(R.id.button1);
        textViewSelectedDate = findViewById(R.id.textView1);

        // Set listener untuk tombol GET DATE
        buttonGetDate.setOnClickListener(v -> showDatePicker());
    }

    private void showDatePicker() {
        // Ambil tanggal saat ini
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        // Buat DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    editTextDate.setText(date);
                    textViewSelectedDate.setText("Selected Date: " + date);
                },
                year, month, day
        );
        datePickerDialog.show();
    }
}
