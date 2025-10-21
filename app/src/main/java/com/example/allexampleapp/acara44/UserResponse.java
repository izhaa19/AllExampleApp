package com.example.allexampleapp.acara44;

import com.google.gson.annotations.SerializedName;

public class UserResponse {
    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    // Asumsi tidak ada data User lengkap yang dikembalikan di sini

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}