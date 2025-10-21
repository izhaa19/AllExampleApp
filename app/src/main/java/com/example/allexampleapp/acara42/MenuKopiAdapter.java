package com.example.allexampleapp.acara42;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.allexampleapp.R;
// Import MenuKopi yang baru dibuat
import com.example.allexampleapp.acara42.MenuKopi;

import java.util.List;

public class MenuKopiAdapter extends RecyclerView.Adapter<MenuKopiAdapter.MenuKopiViewHolder> {

    private Context context;
    private List<MenuKopi> menuList;

    public MenuKopiAdapter(Context context, List<MenuKopi> menuList){
        this.context = context;
        this.menuList = menuList;
    }

    @NonNull
    @Override
    public MenuKopiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        // KOREKSI LAYOUT: Gunakan nama layout yang Anda tentukan
        View view = LayoutInflater.from(context).inflate(R.layout.acara42_item_menukopi, parent, false);
        return new MenuKopiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuKopiViewHolder holder, int position){
        MenuKopi menu = menuList.get(position);

        holder.txtNamaMenu.setText(menu.getNamaMenu());
        holder.txtHargaVarian.setText("Harga: Rp. " + menu.getHargaVarian());
        holder.txtStok.setText("Stok: " + menu.getStok());
    }

    @Override
    public int getItemCount(){ return menuList.size(); }

    static class MenuKopiViewHolder extends RecyclerView.ViewHolder{
        // ID di ambil dari acara42_item_menukopi.xml
        TextView txtNamaMenu, txtHargaVarian, txtStok;

        public MenuKopiViewHolder(@NonNull View itemView){
            super(itemView);
            txtNamaMenu = itemView.findViewById(R.id.txt_nama_menu);
            txtHargaVarian = itemView.findViewById(R.id.txt_harga_varian);
            txtStok = itemView.findViewById(R.id.txt_stok);
        }
    }
}