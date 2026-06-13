package com.example.ecobike;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BicicletasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bicicletas);
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());

        String estacionFiltro = getIntent().getStringExtra("ESTACION");

        TextView tvTitulo = findViewById(R.id.tvTituloBicis);
        if (estacionFiltro != null) {
            tvTitulo.setText("Bicicletas en " + estacionFiltro);
        }

        RecyclerView recycler = findViewById(R.id.recyclerBicis);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        List<Bicicleta> todas = DatosBicicletas.obtener();
        List<Bicicleta> bicis;

        if (estacionFiltro != null) {
            bicis = new ArrayList<>();
            for (Bicicleta b : todas) {
                if (b.getUbicacion().equals(estacionFiltro)) {
                    bicis.add(b);
                }
            }
        } else {
            bicis = todas;
        }

        recycler.setAdapter(new BicicletaAdapter(bicis, bici -> {
            if (bici.isDisponible()) {
                Intent intent = new Intent(this, ReservaActivity.class);
                intent.putExtra("CODIGO", bici.getCodigo());
                intent.putExtra("UBICACION", bici.getUbicacion());
                startActivity(intent);
            } else {
                Toast.makeText(this, "Esa bicicleta está ocupada", Toast.LENGTH_SHORT).show();
            }
        }));
    }
}
