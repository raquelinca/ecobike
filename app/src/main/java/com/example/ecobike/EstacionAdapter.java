package com.example.ecobike;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class EstacionAdapter extends RecyclerView.Adapter<EstacionAdapter.EstacionViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Estacion estacion);
    }

    private List<Estacion> estaciones;
    private OnItemClickListener listener;

    public EstacionAdapter(List<Estacion> estaciones, OnItemClickListener listener) {
        this.estaciones = estaciones;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EstacionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_estacion, parent, false);
        return new EstacionViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull EstacionViewHolder holder, int position) {
        Estacion estacion = estaciones.get(position);

        holder.tvNombre.setText(estacion.getNombre());
        holder.tvDetalle.setText(estacion.getDisponibles() + " bicicletas disponibles");

        if (estacion.getDisponibles() > 0) {
            holder.tvEstado.setText("Disponible");
            holder.tvEstado.setBackgroundResource(R.drawable.bg_pastilla_disponible);
            holder.tvEstado.setTextColor(0xFF0F6E56);
        } else {
            holder.tvEstado.setText("Agotado");
            holder.tvEstado.setBackgroundResource(R.drawable.bg_pastilla_ocupada);
            holder.tvEstado.setTextColor(0xFFA32D2D);
        }

        holder.itemView.setOnClickListener(v -> listener.onItemClick(estacion));
    }

    @Override
    public int getItemCount() {
        return estaciones.size();
    }

    static class EstacionViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDetalle, tvEstado;

        public EstacionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre  = itemView.findViewById(R.id.tvNombreEstacion);
            tvDetalle = itemView.findViewById(R.id.tvDetalleEstacion);
            tvEstado  = itemView.findViewById(R.id.tvEstadoEstacion);
        }
    }
}
