package com.cbtis.plantillabase;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class SegundaActivity extends AppCompatActivity {

    TextView textoBienvenida;
    Button btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segunda);

        textoBienvenida = findViewById(R.id.textoBienvenida);
        btnRegresar = findViewById(R.id.btnRegresar);

        String nombre = getIntent().getStringExtra("nombre_usuario");

        textoBienvenida.setText("Bienvenido " + nombre);

        btnRegresar.setOnClickListener(v -> {
            finish();
        });
    }
}