package com.example.ecobike;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ReservaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reserva);
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());

        int codigo       = getIntent().getIntExtra("CODIGO", 0);
        String ubicacion = getIntent().getStringExtra("UBICACION");

        TextView tvBici = findViewById(R.id.tvBiciReserva);
        tvBici.setText("Bici #" + codigo + " · " + ubicacion);

        Button btnReservar = findViewById(R.id.btnReservar);
        btnReservar.setOnClickListener(v -> {
            Intent intent = new Intent(this, ValidarActivity.class);
            intent.putExtra("CODIGO", codigo);
            intent.putExtra("UBICACION", ubicacion);
            startActivity(intent);
        });
    }
}
