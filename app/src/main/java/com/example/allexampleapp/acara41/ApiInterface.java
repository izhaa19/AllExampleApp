package com.example.allexampleapp.acara41;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface ApiInterface {

    // Endpoint untuk Login
    @FormUrlEncoded
    @POST("tugas_login.php")   // 📌 pastikan path sesuai dengan file di server
    Call<UserResponse> loginUser(
            @Field("email") String email,
            @Field("password") String password
    );

    // Endpoint untuk Register
    @FormUrlEncoded
    @POST("tugas_register.php") // 📌 pastikan path sesuai dengan file di server
    Call<UserResponse> registerUser(
            @Field("nama") String nama,      // harus "nama" (bukan name) biar cocok dengan PHP
            @Field("email") String email,
            @Field("password") String password
    );
}
