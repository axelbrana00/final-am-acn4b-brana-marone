package com.example.burgerhouse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_DETALLE = 1;

    Button btnAgregar1, btnAgregar2, btnAgregar3, btnAgregar4;
    TextView tvPrecio1, tvPrecio2, tvPrecio3, tvPrecio4;
    TextView tvNombre1, tvNombre2, tvNombre3, tvNombre4;
    ImageView ivProducto1, ivProducto2, ivProducto3, ivProducto4;
    ImageView ivCarrito;
    LinearLayout llCarritoItems;
    TextView tvTotal;

    double totalPedido = 0;
    ArrayList<String> listaItems = new ArrayList<>();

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

        ivProducto1 = findViewById(R.id.ivProducto1);
        ivProducto2 = findViewById(R.id.ivProducto2);
        ivProducto3 = findViewById(R.id.ivProducto3);
        ivProducto4 = findViewById(R.id.ivProducto4);

        ivCarrito = findViewById(R.id.ivCarrito);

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

        ivProducto1.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, DetalleProductoActivity.class);
                intent.putExtra("nombre", tvNombre1.getText().toString());
                intent.putExtra("precio", 15000.0);
                intent.putExtra("imagenResId", R.drawable.producto1);
                intent.putExtra("descripcion", getString(R.string.producto1_descripcion));
                startActivityForResult(intent, REQUEST_DETALLE);
            }
        });

        ivProducto2.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, DetalleProductoActivity.class);
                intent.putExtra("nombre", tvNombre2.getText().toString());
                intent.putExtra("precio", 19999.0);
                intent.putExtra("imagenResId", R.drawable.producto2);
                intent.putExtra("descripcion", getString(R.string.producto2_descripcion));
                startActivityForResult(intent, REQUEST_DETALLE);
            }
        });

        ivProducto3.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, DetalleProductoActivity.class);
                intent.putExtra("nombre", tvNombre3.getText().toString());
                intent.putExtra("precio", 12000.0);
                intent.putExtra("imagenResId", R.drawable.producto3);
                intent.putExtra("descripcion", getString(R.string.producto3_descripcion));
                startActivityForResult(intent, REQUEST_DETALLE);
            }
        });

        ivProducto4.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, DetalleProductoActivity.class);
                intent.putExtra("nombre", tvNombre4.getText().toString());
                intent.putExtra("precio", 14500.0);
                intent.putExtra("imagenResId", R.drawable.producto4);
                intent.putExtra("descripcion", getString(R.string.producto4_descripcion));
                startActivityForResult(intent, REQUEST_DETALLE);
            }
        });

        ivCarrito.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, CarritoActivity.class);
                intent.putStringArrayListExtra("items", listaItems);
                intent.putExtra("total", totalPedido);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_DETALLE && resultCode == RESULT_OK && data != null) {
            String nombre = data.getStringExtra("nombre");
            double precio = data.getDoubleExtra("precio", 0);
            agregarProducto(nombre, precio);
        }
    }

    private void agregarProducto(String nombre, double precio) {
        String linea = nombre + " - $" + precio;

        TextView item = new TextView(this);
        item.setText(linea);
        item.setPadding(0, 8, 0, 8);
        item.setTextColor(0xFFFFFFFF);
        llCarritoItems.addView(item);

        listaItems.add(linea);

        totalPedido = totalPedido + precio;
        tvTotal.setText("Total: $" + totalPedido);
    }
}