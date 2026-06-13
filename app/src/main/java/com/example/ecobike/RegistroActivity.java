package com.example.ecobike;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegistroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);
        if (getSupportActionBar() != null) getSupportActionBar().hide();

        findViewById(R.id.btnVolver).setOnClickListener(v -> finish());

        EditText etNombre  = findViewById(R.id.etNombre);
        EditText etUsuario = findViewById(R.id.etNuevoUsuario);
        EditText etClave   = findViewById(R.id.etNuevaClave);
        Button btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> {
            String nombre  = etNombre.getText().toString().trim();
            String usuario = etUsuario.getText().toString().trim();
            String clave   = etClave.getText().toString().trim();

            if (nombre.isEmpty() || usuario.isEmpty() || clave.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_LONG).show();
            } else if (Sesion.existe(usuario)) {
                Toast.makeText(this, "Ese usuario ya existe", Toast.LENGTH_LONG).show();
            } else {
                Sesion.registrar(usuario, clave);
                Toast.makeText(this, "Cuenta creada, ahora ingresa", Toast.LENGTH_LONG).show();
                finish();
            }
        });
    }
}
