package com.example.ecobike;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PrincipalActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        String usuario = getIntent().getStringExtra("USUARIO");
        TextView tvSaludo = findViewById(R.id.tvSaludo);
        if (usuario != null && !usuario.isEmpty()) {
            tvSaludo.setText("Hola, " + usuario);
        }

        RecyclerView recycler = findViewById(R.id.recyclerEstaciones);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        List<Estacion> estaciones = Estacion.obtener();

        recycler.setAdapter(new EstacionAdapter(estaciones, estacion -> {
            Intent intent = new Intent(this, BicicletasActivity.class);
            intent.putExtra("ESTACION", estacion.getNombre());
            startActivity(intent);
        }));

        findViewById(R.id.navMapa).setOnClickListener(v ->
                startActivity(new Intent(this, MapaActivity.class)));

        findViewById(R.id.navReservas).setOnClickListener(v ->
                startActivity(new Intent(this, BicicletasActivity.class)));
    }
}
