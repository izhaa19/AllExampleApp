package com.example.allexampleapp.acara42;

import com.google.gson.annotations.SerializedName;

public class MenuKopi {
    @SerializedName("id")
    private String id;

    // Sesuaikan dengan nama kolom di tabel 'menus'
    @SerializedName("nama")
    private String namaMenu;

    @SerializedName("harga")
    private String hargaVarian;

    @SerializedName("stok")
    private String stok;

    // Constructor 4 parameter
    public MenuKopi(String id, String namaMenu, String hargaVarian, String stok) {
        this.id = id;
        this.namaMenu = namaMenu;
        this.hargaVarian = hargaVarian;
        this.stok = stok;
    }

    // Getters
    public String getId() { return id; }
    public String getNamaMenu() { return namaMenu; }
    public String getHargaVarian() { return hargaVarian; }
    public String getStok() { return stok; }
}