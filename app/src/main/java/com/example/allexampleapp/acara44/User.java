package com.example.allexampleapp.acara44;

import com.google.gson.annotations.SerializedName;

public class User {
    @SerializedName("id")
    private String id;

    @SerializedName("nama")
    private String nama; // Nama Pengguna

    @SerializedName("email")
    private String email; // Email Pengguna (Bukan Varian/Harga)

    // Konstruktor hanya 3 parameter
    public User(String id, String nama, String email) {
        this.id = id;
        this.nama = nama;
        this.email = email;
    }

    // Gunakan Getter lama yang sederhana
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getEmail() { return email; }

    public void setId(String id) { this.id = id; }
    public void setNama(String nama) { this.nama = nama; }
    public void setEmail(String email) { this.email = email; }
}