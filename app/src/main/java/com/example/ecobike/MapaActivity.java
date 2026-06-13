package com.example.ecobike;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MapaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mapa);
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());

        Button btnVerBicis = findViewById(R.id.btnVerBicis);
        btnVerBicis.setOnClickListener(v ->
                startActivity(new Intent(this, BicicletasActivity.class)));
    }
}
