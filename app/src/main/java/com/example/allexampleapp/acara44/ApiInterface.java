package com.example.allexampleapp.acara44;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiInterface {

    // ==========================================================
    // 1. READ (GET ALL) - Mengambil semua data Pengguna
    // ==========================================================
    @GET("get_users.php")
    Call<UsersResponse> getUsers();


    // ==========================================================
    // 2. UPDATE (POST) - Update Data Pengguna (Hanya 3 field)
    // ==========================================================
    // HANYA butuh ID, Nama, dan Email (sesuai data Pengguna)
    @FormUrlEncoded
    @POST("update_user.php")
    Call<UserResponse> updateUser(
            @Field("id") String id,
            @Field("nama") String nama,
            @Field("email") String email
    );


    // ==========================================================
    // 3. DELETE (POST) - Hapus Data Pengguna
    // ==========================================================
    @FormUrlEncoded
    @POST("delete_user.php")
    Call<UserResponse> deleteUser(
            @Field("id") String id
    );

    // CATATAN: Method createUser (untuk Menu Kopi) SUDAH DIHAPUS
    // karena akan dipindahkan ke package Acara 42.
}