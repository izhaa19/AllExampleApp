package com.example.allexampleapp.acara43;

import com.google.gson.annotations.SerializedName; // <-- Tambahkan import ini

public class User {

    // Meskipun nama variabel sama, ini membuat pemetaan lebih eksplisit
    @SerializedName("id")
    private int id;

    @SerializedName("nama")
    private String nama;

    @SerializedName("email")
    private String email;

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getEmail() { return email; }
}