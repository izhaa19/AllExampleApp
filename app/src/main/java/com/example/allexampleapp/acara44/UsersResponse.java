package com.example.allexampleapp.acara44;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class UsersResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("message")
    private String message;

    @SerializedName("data")
    private List<User> data; // List data di bawah key "data"

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public List<User> getData() { return data; }
}