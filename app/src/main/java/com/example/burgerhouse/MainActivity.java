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
    }
}