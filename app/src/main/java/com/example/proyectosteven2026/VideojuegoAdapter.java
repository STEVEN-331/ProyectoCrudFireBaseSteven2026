package com.example.proyectosteven2026;

import android.content.Intent;
import android.view.*;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.proyectosteven2026.clases.Videojuego;
import com.google.firebase.database.*;

import java.util.List;

public class VideojuegoAdapter extends RecyclerView.Adapter<VideojuegoAdapter.ViewHolder> {

    private final List<Videojuego> lista;
    private final DatabaseReference db;

    public VideojuegoAdapter(List<Videojuego> lista) {
        this.lista = lista;
        db = FirebaseDatabase.getInstance().getReference("videojuegos");
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_videojuego, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Videojuego v = lista.get(position);

        holder.tvTitulo.setText(v.getTitulo());
        holder.tvPlataforma.setText(v.getPlataforma());
        holder.tvPrecio.setText("€ " + v.getPrecio());

        Glide.with(holder.ivFoto.getContext())
                .load(v.getImagenUrl())
                .placeholder(R.drawable.placeholder)
                .error(R.drawable.error)
                .into(holder.ivFoto);

        holder.btnEliminar.setOnClickListener(b -> {
            new AlertDialog.Builder(b.getContext())
                    .setTitle("Eliminar")
                    .setMessage("¿Seguro que quieres borrar este videojuego?")
                    .setPositiveButton("Sí", (d, w) -> db.child(v.getId()).removeValue())
                    .setNegativeButton("No", null)
                    .show();
        });

        holder.btnEditar.setOnClickListener(b -> {
            Intent intent = new Intent(b.getContext(), InsertEditVideojuegoActivity.class);
            intent.putExtra("videojuego", v);
            b.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return lista.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvPlataforma, tvPrecio;
        ImageView ivFoto;
        Button btnEditar, btnEliminar;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvPlataforma = itemView.findViewById(R.id.tvPlataforma);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            ivFoto = itemView.findViewById(R.id.ivFoto);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
