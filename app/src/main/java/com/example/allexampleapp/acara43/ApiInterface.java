package com.example.allexampleapp.acara43;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiInterface {

    // ✅ PERBAIKAN: Menggunakan model pembungkus UsersResponse
    @GET("get_users.php")
    Call<UsersResponse> getUsers();
}