package com.example.burgerhouse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class CheckoutActivity extends AppCompatActivity {

    private static final double ENVIO_ESTANDAR = 1000;
    private static final double ENVIO_PRIORITARIO = 2500;
    private static final double ENVIO_RETIRO = 0;

    EditText etNombre;
    RadioGroup rgEnvio, rgTarjeta;
    TextView tvCheckoutSubtotal, tvCheckoutEnvio, tvCheckoutTotal;
    Button btnConfirmarPedido, btnVolverCheckout;

    double subtotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        etNombre = findViewById(R.id.etNombre);
        rgEnvio = findViewById(R.id.rgEnvio);
        rgTarjeta = findViewById(R.id.rgTarjeta);
        tvCheckoutSubtotal = findViewById(R.id.tvCheckoutSubtotal);
        tvCheckoutEnvio = findViewById(R.id.tvCheckoutEnvio);
        tvCheckoutTotal = findViewById(R.id.tvCheckoutTotal);
        btnConfirmarPedido = findViewById(R.id.btnConfirmarPedido);
        btnVolverCheckout = findViewById(R.id.btnVolverCheckout);

        subtotal = getIntent().getDoubleExtra("total", 0);

        actualizarTotales();

        rgEnvio.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                actualizarTotales();
            }
        });

        btnVolverCheckout.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                finish();
            }
        });

        btnConfirmarPedido.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                String nombre = etNombre.getText().toString().trim();

                if (nombre.isEmpty()) {
                    Toast.makeText(CheckoutActivity.this, R.string.checkout_nombre_vacio, Toast.LENGTH_SHORT).show();
                    return;
                }

                guardarPedido(nombre);
            }
        });
    }

    private void guardarPedido(final String nombre) {
        final double total = subtotal + calcularEnvio();
        final String tiempo = calcularTiempo();

        FirebaseUser usuario = FirebaseAuth.getInstance().getCurrentUser();

        Map<String, Object> pedido = new HashMap<>();
        pedido.put("uid", usuario != null ? usuario.getUid() : "");
        pedido.put("nombre", nombre);
        pedido.put("total", total);
        pedido.put("tiempo", tiempo);
        pedido.put("fecha", System.currentTimeMillis());

        btnConfirmarPedido.setEnabled(false);

        FirebaseFirestore.getInstance().collection("pedidos").add(pedido)
                .addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentReference> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(CheckoutActivity.this, R.string.pedido_guardado, Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(CheckoutActivity.this, ConfirmacionActivity.class);
                            intent.putExtra("nombre", nombre);
                            intent.putExtra("total", total);
                            intent.putExtra("tiempo", tiempo);
                            startActivity(intent);
                            finish();
                        } else {
                            btnConfirmarPedido.setEnabled(true);
                            Toast.makeText(CheckoutActivity.this, R.string.pedido_error, Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }

    private double calcularEnvio() {
        int seleccionado = rgEnvio.getCheckedRadioButtonId();
        if (seleccionado == R.id.rbPrioritario) {
            return ENVIO_PRIORITARIO;
        }
        if (seleccionado == R.id.rbRetiro) {
            return ENVIO_RETIRO;
        }
        return ENVIO_ESTANDAR;
    }

    private String calcularTiempo() {
        int seleccionado = rgEnvio.getCheckedRadioButtonId();
        if (seleccionado == R.id.rbPrioritario) {
            return getString(R.string.tiempo_prioritario);
        }
        if (seleccionado == R.id.rbRetiro) {
            return getString(R.string.tiempo_retiro);
        }
        return getString(R.string.tiempo_estandar);
    }

    private void actualizarTotales() {
        double envio = calcularEnvio();
        tvCheckoutSubtotal.setText(getString(R.string.subtotal_formato, subtotal));
        tvCheckoutEnvio.setText(getString(R.string.envio_formato, envio));
        tvCheckoutTotal.setText(getString(R.string.total_pagar_formato, subtotal + envio));
    }
}