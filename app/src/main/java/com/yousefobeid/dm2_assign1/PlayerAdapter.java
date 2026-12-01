package com.yousefobeid.dm2_assign1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.yousefobeid.dm2_assign1.databinding.ItemPlayerBinding;

import java.util.ArrayList;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {
    List<Player> allPlayersList = new ArrayList<>();
    public void setPlayers(List<Player> players) {
        this.allPlayersList = players;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlayerAdapter.PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemPlayerBinding binding = ItemPlayerBinding.inflate(
                LayoutInflater.from(parent.getContext())
                , parent, false);
        return new PlayerViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerAdapter.PlayerViewHolder holder, int position) {

        Player p = allPlayersList.get(position);
        holder.binding.itemNameTv.setText(p.getName());
        holder.binding.itemShirtNumTv.setText(String.valueOf(p.getShirtNum()));
        holder.binding.itemDateOfBirthTv.setText(String.valueOf(p.getDateOfBirth()));
        holder.binding.playerImageIv.setImageBitmap(p.getPhoto());
    }

    @Override
    public int getItemCount() {
        return allPlayersList.size();
    }

    public static class PlayerViewHolder extends RecyclerView.ViewHolder {
        ItemPlayerBinding binding;

        public PlayerViewHolder(ItemPlayerBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
