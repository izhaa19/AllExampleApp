package com.example.allexampleapp.acara42;

import com.example.allexampleapp.acara44.UserResponse; // Tetap gunakan UserResponse/BaseResponse
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface MenuKopiApiInterface {

    @FormUrlEncoded
    // ENDPOINT DIKOREKSI ke file PHP baru
    @POST("insert_menu.php")
    Call<UserResponse> createUser(
            @Field("nama") String nama,
            @Field("harga") String harga,   // Menggunakan nama field yang benar
            @Field("stok") String stok      // Menggunakan nama field yang benar
    );
}