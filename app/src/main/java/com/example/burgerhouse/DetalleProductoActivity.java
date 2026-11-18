package com.example.burgerhouse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleProductoActivity extends AppCompatActivity {

    ImageView ivDetalleProducto;
    TextView tvDetalleNombre, tvDetallePrecio, tvDetalleDescripcion;
    Button btnAgregarDetalle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_producto);

        ivDetalleProducto = findViewById(R.id.ivDetalleProducto);
        tvDetalleNombre = findViewById(R.id.tvDetalleNombre);
        tvDetallePrecio = findViewById(R.id.tvDetallePrecio);
        tvDetalleDescripcion = findViewById(R.id.tvDetalleDescripcion);
        btnAgregarDetalle = findViewById(R.id.btnAgregarDetalle);

        final String nombre = getIntent().getStringExtra("nombre");
        final double precio = getIntent().getDoubleExtra("precio", 0);
        int imagenResId = getIntent().getIntExtra("imagenResId", R.drawable.producto1);
        String descripcion = getIntent().getStringExtra("descripcion");

        tvDetalleNombre.setText(nombre);
        tvDetallePrecio.setText("$" + precio);
        tvDetalleDescripcion.setText(descripcion);
        ivDetalleProducto.setImageResource(imagenResId);

        btnAgregarDetalle.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("nombre", nombre);
            resultIntent.putExtra("precio", precio);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}