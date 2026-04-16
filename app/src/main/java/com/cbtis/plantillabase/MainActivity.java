package com.cbtis.plantillabase;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    EditText inputNombre;
    Button btnIr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputNombre = findViewById(R.id.inputNombre);
        btnIr = findViewById(R.id.btnIr);

        btnIr.setOnClickListener(v -> {

            String nombre = inputNombre.getText().toString();

            if(nombre.isEmpty()){
                inputNombre.setError("Escribe tu nombre");
                return;
            }

            Intent intent = new Intent(MainActivity.this, SegundaActivity.class);
            intent.putExtra("nombre_usuario", nombre);

            startActivity(intent);
        });

    }
}