package com.example.allexampleapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Locale;

public class AutoCompleteTextViewActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MahasiswaAdapter adapter;
    private ArrayList<Mahasiswa> mahasiswaArrayList;
    private AutoCompleteTextView autoCompleteTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.autocompleteview_layout);

        autoCompleteTextView = findViewById(R.id.autoCompleteMahasiswa);
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Data mahasiswa
        mahasiswaArrayList = new ArrayList<>();
        mahasiswaArrayList.add(new Mahasiswa("Dimas Maulana", "1414370309", "123456789"));
        mahasiswaArrayList.add(new Mahasiswa("Fadly Yonk", "1214234560", "987654321"));
        mahasiswaArrayList.add(new Mahasiswa("Ariyandi Nugaraha", "1214230345", "987648765"));
        mahasiswaArrayList.add(new Mahasiswa("Aham Siswana", "1214378098", "098758124"));

        adapter = new MahasiswaAdapter(mahasiswaArrayList);
        recyclerView.setAdapter(adapter);

        // Setup AutoCompleteTextView
        ArrayList<String> namaList = new ArrayList<>();
        for (Mahasiswa m : mahasiswaArrayList) {
            namaList.add(m.nama);
        }
        ArrayAdapter<String> autoAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_dropdown_item_1line, namaList);
        autoCompleteTextView.setAdapter(autoAdapter);

        autoCompleteTextView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterList(s.toString());
            }
            @Override
            public void afterTextChanged(Editable s) { }
        });
    }

    private void filterList(String query) {
        ArrayList<Mahasiswa> filteredList = new ArrayList<>();
        for (Mahasiswa m : mahasiswaArrayList) {
            if (m.nama.toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                filteredList.add(m);
            }
        }
        adapter.updateList(filteredList);
    }

    // Inner class Mahasiswa (harus static)
    public static class Mahasiswa {
        String nama, npm, nohp;
        public Mahasiswa(String nama, String npm, String nohp) {
            this.nama = nama;
            this.npm = npm;
            this.nohp = nohp;
        }
    }

    // Inner class MahasiswaAdapter
    public class MahasiswaAdapter extends RecyclerView.Adapter<MahasiswaAdapter.MahasiswaViewHolder> {

        private ArrayList<Mahasiswa> dataList;

        public MahasiswaAdapter(ArrayList<Mahasiswa> dataList) {
            this.dataList = dataList;
        }

        public void updateList(ArrayList<Mahasiswa> newList) {
            dataList = newList;
            notifyDataSetChanged();
        }

        @NonNull
        @Override
        public MahasiswaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            CardView cardView = new CardView(parent.getContext());
            cardView.setLayoutParams(new ViewGroup.MarginLayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            cardView.setRadius(12f);
            cardView.setCardElevation(6f);
            cardView.setUseCompatPadding(true);

            LinearLayout linearLayout = new LinearLayout(parent.getContext());
            linearLayout.setOrientation(LinearLayout.VERTICAL);
            linearLayout.setPadding(16,16,16,16);
            cardView.addView(linearLayout);

            TextView txtNama = new TextView(parent.getContext());
            txtNama.setTextSize(18f);
            linearLayout.addView(txtNama);

            TextView txtNpm = new TextView(parent.getContext());
            linearLayout.addView(txtNpm);

            TextView txtNohp = new TextView(parent.getContext());
            linearLayout.addView(txtNohp);

            return new MahasiswaViewHolder(cardView, txtNama, txtNpm, txtNohp);
        }

        @Override
        public void onBindViewHolder(@NonNull MahasiswaViewHolder holder, int position) {
            Mahasiswa mhs = dataList.get(position);
            holder.txtNama.setText(mhs.nama);
            holder.txtNpm.setText(mhs.npm);
            holder.txtNohp.setText(mhs.nohp);
        }

        @Override
        public int getItemCount() {
            return (dataList != null) ? dataList.size() : 0;
        }

        public class MahasiswaViewHolder extends RecyclerView.ViewHolder {
            TextView txtNama, txtNpm, txtNohp;
            public MahasiswaViewHolder(@NonNull CardView itemView, TextView txtNama, TextView txtNpm, TextView txtNohp) {
                super(itemView);
                this.txtNama = txtNama;
                this.txtNpm = txtNpm;
                this.txtNohp = txtNohp;
            }
        }
    }
}
