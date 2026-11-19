package com.example.burgerhouse;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

public class CarritoActivity extends AppCompatActivity {

    LinearLayout llCarritoLista;
    TextView tvCarritoTotal;
    Button btnSeguirComprando, btnFinalizarCompra;

    ArrayList<String> nombres = new ArrayList<>();
    ArrayList<Double> precios = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_carrito);

        llCarritoLista = findViewById(R.id.llCarritoLista);
        tvCarritoTotal = findViewById(R.id.tvCarritoTotal);
        btnSeguirComprando = findViewById(R.id.btnSeguirComprando);
        btnFinalizarCompra = findViewById(R.id.btnFinalizarCompra);

        ArrayList<String> nombresRecibidos = getIntent().getStringArrayListExtra("nombres");
        double[] preciosRecibidos = getIntent().getDoubleArrayExtra("precios");

        if (nombresRecibidos != null && preciosRecibidos != null) {
            for (int i = 0; i < nombresRecibidos.size(); i++) {
                nombres.add(nombresRecibidos.get(i));
                precios.add(preciosRecibidos[i]);
            }
        }

        mostrarLista();

        btnSeguirComprando.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                finish();
            }
        });

        btnFinalizarCompra.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                if (nombres.isEmpty()) {
                    Toast.makeText(CarritoActivity.this, R.string.carrito_vacio, Toast.LENGTH_SHORT).show();
                    return;
                }

                Intent intent = new Intent(CarritoActivity.this, CheckoutActivity.class);
                intent.putExtra("total", calcularTotal());
                startActivity(intent);
            }
        });
    }

    private double calcularTotal() {
        double total = 0;
        for (int i = 0; i < precios.size(); i++) {
            total = total + precios.get(i);
        }
        return total;
    }

    private void mostrarLista() {
        llCarritoLista.removeAllViews();

        for (int i = 0; i < nombres.size(); i++) {
            final int posicion = i;

            LinearLayout fila = new LinearLayout(this);
            fila.setOrientation(LinearLayout.HORIZONTAL);
            fila.setGravity(android.view.Gravity.CENTER_VERTICAL);
            fila.setPadding(0, 8, 0, 8);

            TextView item = new TextView(this);
            item.setText(nombres.get(i) + " - $" + precios.get(i));
            item.setTextSize(18);
            item.setLayoutParams(new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

            Button btnQuitar = new Button(this);
            btnQuitar.setText(R.string.btn_quitar);
            btnQuitar.setTextColor(ContextCompat.getColor(this, R.color.blanco));
            btnQuitar.setBackgroundTintList(ColorStateList.valueOf(
                    ContextCompat.getColor(this, R.color.rojo_burger)));
            btnQuitar.setOnClickListener(new android.view.View.OnClickListener() {
                @Override
                public void onClick(android.view.View v) {
                    nombres.remove(posicion);
                    precios.remove(posicion);
                    devolverResultado();
                    mostrarLista();
                }
            });

            fila.addView(item);
            fila.addView(btnQuitar);
            llCarritoLista.addView(fila);
        }

        tvCarritoTotal.setText(getString(R.string.total_formato, calcularTotal()));
    }

    private void devolverResultado() {
        double[] preciosArray = new double[precios.size()];
        for (int i = 0; i < precios.size(); i++) {
            preciosArray[i] = precios.get(i);
        }

        Intent resultIntent = new Intent();
        resultIntent.putStringArrayListExtra("nombres", nombres);
        resultIntent.putExtra("precios", preciosArray);
        setResult(RESULT_OK, resultIntent);
    }
}