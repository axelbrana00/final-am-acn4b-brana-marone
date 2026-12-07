package com.example.burgerhouse;

import android.os.Bundle;
import android.util.TypedValue;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PedidosActivity extends AppCompatActivity {

    LinearLayout llPedidos;
    TextView tvSinPedidos;
    Button btnVolverPedidos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pedidos);

        llPedidos = findViewById(R.id.llPedidos);
        tvSinPedidos = findViewById(R.id.tvSinPedidos);
        btnVolverPedidos = findViewById(R.id.btnVolverPedidos);

        btnVolverPedidos.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                finish();
            }
        });

        cargarPedidos();
    }

    private void cargarPedidos() {
        FirebaseUser usuario = FirebaseAuth.getInstance().getCurrentUser();
        if (usuario == null) {
            finish();
            return;
        }

        FirebaseFirestore.getInstance().collection("pedidos")
                .whereEqualTo("uid", usuario.getUid())
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (!task.isSuccessful()) {
                            Toast.makeText(PedidosActivity.this, R.string.pedidos_error, Toast.LENGTH_SHORT).show();
                            return;
                        }

                        List<DocumentSnapshot> pedidos = new ArrayList<>(task.getResult().getDocuments());

                        if (pedidos.isEmpty()) {
                            tvSinPedidos.setVisibility(android.view.View.VISIBLE);
                            return;
                        }

                        Collections.sort(pedidos, new Comparator<DocumentSnapshot>() {
                            @Override
                            public int compare(DocumentSnapshot a, DocumentSnapshot b) {
                                Long fechaA = a.getLong("fecha");
                                Long fechaB = b.getLong("fecha");
                                long valorA = fechaA != null ? fechaA : 0;
                                long valorB = fechaB != null ? fechaB : 0;
                                return Long.compare(valorB, valorA);
                            }
                        });

                        for (DocumentSnapshot pedido : pedidos) {
                            mostrarPedido(pedido);
                        }
                    }
                });
    }

    private void mostrarPedido(DocumentSnapshot pedido) {
        Long fecha = pedido.getLong("fecha");
        Double total = pedido.getDouble("total");
        String nombre = pedido.getString("nombre");
        String tiempo = pedido.getString("tiempo");

        String fechaTexto = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(new Date(fecha != null ? fecha : 0));

        TextView tvPedido = new TextView(this);
        tvPedido.setText(getString(R.string.pedido_item_formato,
                fechaTexto,
                nombre != null ? nombre : "",
                getString(R.string.total_formato, total != null ? total : 0.0),
                tiempo != null ? tiempo : ""));
        tvPedido.setTextSize(TypedValue.COMPLEX_UNIT_PX, getResources().getDimension(R.dimen.texto_opcion));
        tvPedido.setPadding(0, getResources().getDimensionPixelSize(R.dimen.padding_mediano),
                0, getResources().getDimensionPixelSize(R.dimen.padding_mediano));

        llPedidos.addView(tvPedido);
    }
}
