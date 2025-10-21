package com.example.allexampleapp.acara44;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.allexampleapp.R;

import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private Context context;
    private List<User> userList;

    public UserAdapter(Context context, List<User> userList){
        this.context = context;
        this.userList = userList;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(context).inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position){
        User user = userList.get(position);

        // --- KOREKSI DI SINI ---
        // Ganti getNamaMenu() menjadi getNama()
        holder.txtNama.setText(user.getNama());

        // Ganti getVarianHarga() menjadi getEmail()
        holder.txtEmail.setText(user.getEmail());

        holder.txtId.setText(user.getId());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, UpdateDeleteActivity.class);
            intent.putExtra("USER_ID", user.getId());

            // KOREKSI: Gunakan Getter yang benar untuk intent
            intent.putExtra("USER_NAME", user.getNama());
            intent.putExtra("USER_EMAIL", user.getEmail());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount(){ return userList.size(); }

    static class UserViewHolder extends RecyclerView.ViewHolder{
        TextView txtNama, txtEmail, txtId;

        public UserViewHolder(@NonNull View itemView){
            super(itemView);
            txtNama = itemView.findViewById(R.id.txtNama);
            txtEmail = itemView.findViewById(R.id.txtEmail);
            txtId = itemView.findViewById(R.id.txtId);
        }
    }
}