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
import com.example.iot_lab4.entity.Categoria;

import java.util.List;

public class CategoriasAdapter extends RecyclerView.Adapter<CategoriasAdapter.CategoriaViewHolder> {

    private List<Categoria> categorias;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Categoria categoria);
    }

    public CategoriasAdapter(List<Categoria> categorias, OnItemClickListener listener) {
        this.categorias = categorias;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CategoriaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_categoria, parent, false);
        return new CategoriaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoriaViewHolder holder, int position) {
        Categoria categoria = categorias.get(position);
        holder.tvNombre.setText(categoria.getStrCategory());
        holder.tvDescripcion.setText(categoria.getStrCategoryDescription());
        
        Glide.with(holder.itemView.getContext())
                .load(categoria.getStrCategoryThumb())
                .into(holder.ivImagen);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(categoria);
            }
        });
    }

    @Override
    public int getItemCount() {
        return categorias == null ? 0 : categorias.size();
    }

    static class CategoriaViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImagen;
        TextView tvNombre;
        TextView tvDescripcion;

        public CategoriaViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImagen = itemView.findViewById(R.id.ivCategoriaImagen);
            tvNombre = itemView.findViewById(R.id.tvCategoriaNombre);
            tvDescripcion = itemView.findViewById(R.id.tvCategoriaDescripcion);
        }
    }
}
