package com.example.allexampleapp.acara41;

import com.google.gson.annotations.SerializedName;

public class User {

    @SerializedName("id")
    private int id;   // ✅ ubah jadi int

    @SerializedName("nama")
    private String nama;

    @SerializedName("email")
    private String email;

    // Getter
    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return email;
    }
}
