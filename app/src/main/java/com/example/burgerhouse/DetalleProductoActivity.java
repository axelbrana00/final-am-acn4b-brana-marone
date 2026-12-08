package com.example.burgerhouse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;

import androidx.appcompat.app.AppCompatActivity;

public class DetalleProductoActivity extends AppCompatActivity {

    private static final double PRECIO_EXTRA_CARNE = 3000;
    private static final double PRECIO_EXTRA_CHEDDAR = 1000;
    private static final double PRECIO_PAPAS_GRANDES = 1500;
    private static final int MAX_CANTIDAD = 5;

    ImageView ivDetalleProducto;
    TextView tvDetalleNombre, tvDetallePrecio, tvDetalleDescripcion;
    TextView tvCantExtraCarne, tvCantExtraCheddar, tvCantPapasGrandes;
    TextView tvCantSinSalsas, tvCantSinTomate, tvCantSinLechuga;
    Button btnMenosExtraCarne, btnMasExtraCarne, btnMenosExtraCheddar, btnMasExtraCheddar;
    Button btnMenosPapasGrandes, btnMasPapasGrandes, btnMenosSinSalsas, btnMasSinSalsas;
    Button btnMenosSinTomate, btnMasSinTomate, btnMenosSinLechuga, btnMasSinLechuga;
    Button btnAgregarDetalle;
    Button btnVolverDetalle;

    String nombreBase;
    double precioBase;

    int extraCarne = 0;
    int extraCheddar = 0;
    int papasGrandes = 0;
    int sinSalsas = 0;
    int sinTomate = 0;
    int sinLechuga = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_producto);

        ivDetalleProducto = findViewById(R.id.ivDetalleProducto);
        tvDetalleNombre = findViewById(R.id.tvDetalleNombre);
        tvDetallePrecio = findViewById(R.id.tvDetallePrecio);
        tvDetalleDescripcion = findViewById(R.id.tvDetalleDescripcion);

        tvCantExtraCarne = findViewById(R.id.tvCantExtraCarne);
        tvCantExtraCheddar = findViewById(R.id.tvCantExtraCheddar);
        tvCantPapasGrandes = findViewById(R.id.tvCantPapasGrandes);
        tvCantSinSalsas = findViewById(R.id.tvCantSinSalsas);
        tvCantSinTomate = findViewById(R.id.tvCantSinTomate);
        tvCantSinLechuga = findViewById(R.id.tvCantSinLechuga);

        btnMenosExtraCarne = findViewById(R.id.btnMenosExtraCarne);
        btnMasExtraCarne = findViewById(R.id.btnMasExtraCarne);
        btnMenosExtraCheddar = findViewById(R.id.btnMenosExtraCheddar);
        btnMasExtraCheddar = findViewById(R.id.btnMasExtraCheddar);
        btnMenosPapasGrandes = findViewById(R.id.btnMenosPapasGrandes);
        btnMasPapasGrandes = findViewById(R.id.btnMasPapasGrandes);
        btnMenosSinSalsas = findViewById(R.id.btnMenosSinSalsas);
        btnMasSinSalsas = findViewById(R.id.btnMasSinSalsas);
        btnMenosSinTomate = findViewById(R.id.btnMenosSinTomate);
        btnMasSinTomate = findViewById(R.id.btnMasSinTomate);
        btnMenosSinLechuga = findViewById(R.id.btnMenosSinLechuga);
        btnMasSinLechuga = findViewById(R.id.btnMasSinLechuga);

        btnAgregarDetalle = findViewById(R.id.btnAgregarDetalle);

        nombreBase = getIntent().getStringExtra("nombre");
        precioBase = getIntent().getDoubleExtra("precio", 0);
        int imagenResId = getIntent().getIntExtra("imagenResId", R.drawable.producto1);
        String descripcion = getIntent().getStringExtra("descripcion");

        tvDetalleNombre.setText(nombreBase);
        tvDetalleDescripcion.setText(descripcion);
        ivDetalleProducto.setImageResource(imagenResId);
        String imagenUrl = getIntent().getStringExtra("imagenUrl");
        if (imagenUrl != null) {
            Glide.with(this).load(imagenUrl).placeholder(imagenResId).into(ivDetalleProducto);
        }
        actualizarVista();

        btnMasExtraCarne.setOnClickListener(v -> {
            if (extraCarne < MAX_CANTIDAD) {
                extraCarne++;
            }
            actualizarVista();
        });
        btnMenosExtraCarne.setOnClickListener(v -> {
            if (extraCarne > 0) {
                extraCarne--;
            }
            actualizarVista();
        });

        btnMasExtraCheddar.setOnClickListener(v -> {
            if (extraCheddar < MAX_CANTIDAD) {
                extraCheddar++;
            }
            actualizarVista();
        });
        btnMenosExtraCheddar.setOnClickListener(v -> {
            if (extraCheddar > 0) {
                extraCheddar--;
            }
            actualizarVista();
        });

        btnMasPapasGrandes.setOnClickListener(v -> {
            if (papasGrandes < MAX_CANTIDAD) {
                papasGrandes++;
            }
            actualizarVista();
        });
        btnMenosPapasGrandes.setOnClickListener(v -> {
            if (papasGrandes > 0) {
                papasGrandes--;
            }
            actualizarVista();
        });

        btnMasSinSalsas.setOnClickListener(v -> {
            sinSalsas = 1;
            actualizarVista();
        });
        btnMenosSinSalsas.setOnClickListener(v -> {
            sinSalsas = 0;
            actualizarVista();
        });

        btnMasSinTomate.setOnClickListener(v -> {
            sinTomate = 1;
            actualizarVista();
        });
        btnMenosSinTomate.setOnClickListener(v -> {
            sinTomate = 0;
            actualizarVista();
        });

        btnMasSinLechuga.setOnClickListener(v -> {
            sinLechuga = 1;
            actualizarVista();
        });
        btnMenosSinLechuga.setOnClickListener(v -> {
            sinLechuga = 0;
            actualizarVista();
        });

        btnAgregarDetalle.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("nombre", armarNombre());
            resultIntent.putExtra("precio", calcularPrecio());
            setResult(RESULT_OK, resultIntent);
            finish();
        });
        btnVolverDetalle = findViewById(R.id.btnVolverDetalle);

        btnVolverDetalle.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                finish();
            }
        });
    }

    private double calcularPrecio() {
        return precioBase
                + extraCarne * PRECIO_EXTRA_CARNE
                + extraCheddar * PRECIO_EXTRA_CHEDDAR
                + papasGrandes * PRECIO_PAPAS_GRANDES;
    }

    private String armarNombre() {
        String extras = "";
        if (extraCarne > 0) {
            extras = extras + "extra carne x" + extraCarne + ", ";
        }
        if (extraCheddar > 0) {
            extras = extras + "extra cheddar x" + extraCheddar + ", ";
        }
        if (papasGrandes > 0) {
            extras = extras + "papas grandes x" + papasGrandes + ", ";
        }
        if (sinSalsas == 1) {
            extras = extras + "sin salsas, ";
        }
        if (sinTomate == 1) {
            extras = extras + "sin tomate, ";
        }
        if (sinLechuga == 1) {
            extras = extras + "sin lechuga, ";
        }
        if (extras.isEmpty()) {
            return nombreBase;
        }
        extras = extras.substring(0, extras.length() - 2);
        return nombreBase + " (" + extras + ")";
    }

    private void actualizarVista() {
        tvCantExtraCarne.setText(String.valueOf(extraCarne));
        tvCantExtraCheddar.setText(String.valueOf(extraCheddar));
        tvCantPapasGrandes.setText(String.valueOf(papasGrandes));
        tvCantSinSalsas.setText(String.valueOf(sinSalsas));
        tvCantSinTomate.setText(String.valueOf(sinTomate));
        tvCantSinLechuga.setText(String.valueOf(sinLechuga));
        tvDetallePrecio.setText("$" + calcularPrecio());
    }
}