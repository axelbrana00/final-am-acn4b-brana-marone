package com.example.burgerhouse;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAgregar1, btnAgregar2, btnAgregar3, btnAgregar4;
    TextView tvPrecio1, tvPrecio2, tvPrecio3, tvPrecio4;
    TextView tvNombre1, tvNombre2, tvNombre3, tvNombre4;
    LinearLayout llCarritoItems;
    TextView tvTotal;

    double totalPedido = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAgregar1 = findViewById(R.id.btnAgregar1);
        btnAgregar2 = findViewById(R.id.btnAgregar2);
        btnAgregar3 = findViewById(R.id.btnAgregar3);
        btnAgregar4 = findViewById(R.id.btnAgregar4);

        tvPrecio1 = findViewById(R.id.tvPrecio1);
        tvPrecio2 = findViewById(R.id.tvPrecio2);
        tvPrecio3 = findViewById(R.id.tvPrecio3);
        tvPrecio4 = findViewById(R.id.tvPrecio4);

        tvNombre1 = findViewById(R.id.tvNombre1);
        tvNombre2 = findViewById(R.id.tvNombre2);
        tvNombre3 = findViewById(R.id.tvNombre3);
        tvNombre4 = findViewById(R.id.tvNombre4);

        llCarritoItems = findViewById(R.id.llCarritoItems);
        tvTotal = findViewById(R.id.tvTotal);

        btnAgregar1.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                agregarProducto(tvNombre1.getText().toString(), 15000);
            }
        });

        btnAgregar2.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                agregarProducto(tvNombre2.getText().toString(), 19999);
            }
        });

        btnAgregar3.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                agregarProducto(tvNombre3.getText().toString(), 12000);
            }
        });

        btnAgregar4.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                agregarProducto(tvNombre4.getText().toString(), 14500);
            }
        });
    }

    private void agregarProducto(String nombre, double precio) {
        TextView item = new TextView(this);
        item.setText(nombre + " - $" + precio);
        item.setPadding(0, 8, 0, 8);
        item.setTextColor(0xFFFFFFFF);
        llCarritoItems.addView(item);

        totalPedido = totalPedido + precio;
        tvTotal.setText("Total: $" + totalPedido);
    }
    }
