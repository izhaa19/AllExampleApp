package com.example.allexampleapp.acara43;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class UsersResponse {

    @SerializedName("success")
    private boolean success;

    // 💡 Pastikan field ini ada di model Anda
    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private List<User> data;

    // Getters
    public boolean isSuccess() {
        return success;
    }

    // 💡 TAMBAHKAN GETTER INI
    public String getMessage() {
        return message;
    }

    public List<User> getData() {
        return data;
    }
}