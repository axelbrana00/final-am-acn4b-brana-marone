package com.example.burgerhouse;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class CarritoActivity extends AppCompatActivity {

    LinearLayout llCarritoLista;
    TextView tvCarritoTotal;
    Button btnSeguirComprando, btnFinalizarCompra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrito);

        llCarritoLista = findViewById(R.id.llCarritoLista);
        tvCarritoTotal = findViewById(R.id.tvCarritoTotal);
        btnSeguirComprando = findViewById(R.id.btnSeguirComprando);
        btnFinalizarCompra = findViewById(R.id.btnFinalizarCompra);

        ArrayList<String> items = getIntent().getStringArrayListExtra("items");
        double total = getIntent().getDoubleExtra("total", 0);

        if (items != null) {
            for (String linea : items) {
                TextView item = new TextView(this);
                item.setText(linea);
                item.setTextSize(18);
                item.setPadding(0, 8, 0, 8);
                llCarritoLista.addView(item);
            }
        }

        tvCarritoTotal.setText("Total: $" + total);

        btnSeguirComprando.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                finish();
            }
        });
    }
}