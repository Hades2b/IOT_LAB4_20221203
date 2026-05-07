package com.example.iot_lab4.fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.iot_lab4.R;
import com.example.iot_lab4.entity.Plato;

import java.util.List;

public class PlatosAdapter extends RecyclerView.Adapter<PlatosAdapter.PlatoViewHolder> {

    private List<Plato> platos;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Plato plato);
    }

    public PlatosAdapter(List<Plato> platos, OnItemClickListener listener) {
        this.platos = platos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public PlatoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plato, parent, false);
        return new PlatoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlatoViewHolder holder, int position) {
        Plato plato = platos.get(position);
        holder.tvNombre.setText(plato.getStrMeal());
        holder.tvId.setText("ID: "+plato.getIdMeal());
        
        Glide.with(holder.itemView.getContext())
                .load(plato.getStrMealThumb())
                .into(holder.ivImagen);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(plato);
            }
        });
    }

    @Override
    public int getItemCount() {
        return platos == null ? 0 : platos.size();
    }

    static class PlatoViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImagen;
        TextView tvNombre;
        TextView tvId;


        public PlatoViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImagen = itemView.findViewById(R.id.ivPlatoImagen);
            tvNombre = itemView.findViewById(R.id.tvPlatoNombre);
            tvId = itemView.findViewById(R.id.tvPlatoId);
        }
    }
}
