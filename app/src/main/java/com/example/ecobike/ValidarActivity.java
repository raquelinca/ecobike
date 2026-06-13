package com.example.ecobike;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class ValidarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_validar);
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());

        int codigo       = getIntent().getIntExtra("CODIGO", 0);
        String ubicacion = getIntent().getStringExtra("UBICACION");

        TextView tvBici = findViewById(R.id.tvBiciValidar);
        TextView tvPin  = findViewById(R.id.tvPin);

        tvBici.setText("Bici #" + codigo + " · " + ubicacion);

        final int pin = 1000 + new Random().nextInt(9000);
        tvPin.setText(String.valueOf(pin));

        Button btnEnviar = findViewById(R.id.btnEnviar);
        btnEnviar.setOnClickListener(v -> {
            Intent enviar = new Intent(Intent.ACTION_SEND);
            enviar.setType("text/plain");
            enviar.putExtra(Intent.EXTRA_SUBJECT, "Tu reserva EcoBike");
            enviar.putExtra(Intent.EXTRA_TEXT,
                    "Reserva EcoBike\nBici #" + codigo + " · " + ubicacion +
                            "\nPIN: " + pin + "\nTarifa: $2/hora · Incluye seguro");
            startActivity(Intent.createChooser(enviar, "Enviar PIN por..."));
        });

        Button btnTerminar = findViewById(R.id.btnTerminar);
        btnTerminar.setOnClickListener(v -> {
            Intent intent = new Intent(this, PrincipalActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
    }
}
