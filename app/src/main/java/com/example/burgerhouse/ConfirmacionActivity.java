package com.example.burgerhouse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmacionActivity extends AppCompatActivity {

    TextView tvConfirmacionGracias, tvConfirmacionTotal, tvConfirmacionTiempo;
    Button btnVolverInicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmacion);

        tvConfirmacionGracias = findViewById(R.id.tvConfirmacionGracias);
        tvConfirmacionTotal = findViewById(R.id.tvConfirmacionTotal);
        tvConfirmacionTiempo = findViewById(R.id.tvConfirmacionTiempo);
        btnVolverInicio = findViewById(R.id.btnVolverInicio);

        String nombre = getIntent().getStringExtra("nombre");
        double total = getIntent().getDoubleExtra("total", 0);
        String tiempo = getIntent().getStringExtra("tiempo");

        if (nombre != null && !nombre.isEmpty()) {
            tvConfirmacionGracias.setText(getString(R.string.gracias_nombre_formato, nombre));
        } else {
            tvConfirmacionGracias.setText(R.string.gracias_default);
        }
        tvConfirmacionTotal.setText(getString(R.string.total_formato, total));

        if (tiempo != null) {
            tvConfirmacionTiempo.setText(getString(R.string.tiempo_formato, tiempo));
        }

        btnVolverInicio.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(ConfirmacionActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}