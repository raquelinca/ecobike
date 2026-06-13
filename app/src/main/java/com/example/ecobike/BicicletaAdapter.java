package com.example.ecobike;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BicicletaAdapter extends RecyclerView.Adapter<BicicletaAdapter.BiciViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Bicicleta bici);
    }

    private List<Bicicleta> bicis;
    private OnItemClickListener listener;

    public BicicletaAdapter(List<Bicicleta> bicis, OnItemClickListener listener) {
        this.bicis = bicis;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BiciViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bicicleta, parent, false);
        return new BiciViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BiciViewHolder holder, int position) {
        Bicicleta bici = bicis.get(position);
        holder.tvBici.setText("Bici #" + bici.getCodigo() + " · " + bici.getUbicacion());

        if (bici.isDisponible()) {
            holder.tvEstado.setText("$2/hora · Con seguro");
            holder.tvEstado.setTextColor(0xFF5F5E5A);
            holder.tvPastilla.setText("Disponible");
            holder.tvPastilla.setBackgroundResource(R.drawable.bg_pastilla_disponible);
            holder.tvPastilla.setTextColor(0xFF0F6E56);
        } else {
            holder.tvEstado.setText("No disponible ahora");
            holder.tvEstado.setTextColor(0xFF5F5E5A);
            holder.tvPastilla.setText("Ocupada");
            holder.tvPastilla.setBackgroundResource(R.drawable.bg_pastilla_ocupada);
            holder.tvPastilla.setTextColor(0xFFA32D2D);
        }

        holder.itemView.setOnClickListener(v -> listener.onItemClick(bici));
    }

    @Override
    public int getItemCount() {
        return bicis.size();
    }

    static class BiciViewHolder extends RecyclerView.ViewHolder {
        TextView tvBici, tvEstado, tvPastilla;

        public BiciViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBici     = itemView.findViewById(R.id.tvBici);
            tvEstado   = itemView.findViewById(R.id.tvEstado);
            tvPastilla = itemView.findViewById(R.id.tvPastilla);
        }
    }
}
