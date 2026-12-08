package com.example.burgerhouse;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_DETALLE = 1;
    private static final int REQUEST_CARRITO = 2;

    Button btnAgregar1, btnAgregar2, btnAgregar3, btnAgregar4;
    TextView tvPrecio1, tvPrecio2, tvPrecio3, tvPrecio4;
    TextView tvNombre1, tvNombre2, tvNombre3, tvNombre4;
    ImageView ivProducto1, ivProducto2, ivProducto3, ivProducto4;
    ImageView ivCarrito;
    TextView tvCerrarSesion;
    TextView tvSaludo;
    TextView tvMisPedidos;
    LinearLayout llCarritoItems;
    TextView tvTotal;

    double totalPedido = 0;
    double[] precios = {15000, 19999, 12000, 14500};
    String[] imagenes = new String[4];
    ArrayList<String> listaNombres = new ArrayList<>();
    ArrayList<Double> listaPrecios = new ArrayList<>();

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
        tvCerrarSesion = findViewById(R.id.tvCerrarSesion);
        tvSaludo = findViewById(R.id.tvSaludo);
        tvMisPedidos = findViewById(R.id.tvMisPedidos);

        llCarritoItems = findViewById(R.id.llCarritoItems);
        tvTotal = findViewById(R.id.tvTotal);

        btnAgregar1.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                agregarProducto(tvNombre1.getText().toString(), precios[0]);
            }
        });

        btnAgregar2.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                agregarProducto(tvNombre2.getText().toString(), precios[1]);
            }
        });

        btnAgregar3.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                agregarProducto(tvNombre3.getText().toString(), precios[2]);
            }
        });

        btnAgregar4.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                agregarProducto(tvNombre4.getText().toString(), precios[3]);
            }
        });

        ivProducto1.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, DetalleProductoActivity.class);
                intent.putExtra("nombre", tvNombre1.getText().toString());
                intent.putExtra("precio", precios[0]);
                intent.putExtra("imagenResId", R.drawable.producto1);
                intent.putExtra("imagenUrl", imagenes[0]);
                intent.putExtra("descripcion", getString(R.string.producto1_descripcion));
                startActivityForResult(intent, REQUEST_DETALLE);
            }
        });

        ivProducto2.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, DetalleProductoActivity.class);
                intent.putExtra("nombre", tvNombre2.getText().toString());
                intent.putExtra("precio", precios[1]);
                intent.putExtra("imagenResId", R.drawable.producto2);
                intent.putExtra("imagenUrl", imagenes[1]);
                intent.putExtra("descripcion", getString(R.string.producto2_descripcion));
                startActivityForResult(intent, REQUEST_DETALLE);
            }
        });

        ivProducto3.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, DetalleProductoActivity.class);
                intent.putExtra("nombre", tvNombre3.getText().toString());
                intent.putExtra("precio", precios[2]);
                intent.putExtra("imagenResId", R.drawable.producto3);
                intent.putExtra("imagenUrl", imagenes[2]);
                intent.putExtra("descripcion", getString(R.string.producto3_descripcion));
                startActivityForResult(intent, REQUEST_DETALLE);
            }
        });

        ivProducto4.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                Intent intent = new Intent(MainActivity.this, DetalleProductoActivity.class);
                intent.putExtra("nombre", tvNombre4.getText().toString());
                intent.putExtra("precio", precios[3]);
                intent.putExtra("imagenResId", R.drawable.producto4);
                intent.putExtra("imagenUrl", imagenes[3]);
                intent.putExtra("descripcion", getString(R.string.producto4_descripcion));
                startActivityForResult(intent, REQUEST_DETALLE);
            }
        });

        ivCarrito.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                double[] preciosArray = new double[listaPrecios.size()];
                for (int i = 0; i < listaPrecios.size(); i++) {
                    preciosArray[i] = listaPrecios.get(i);
                }

                Intent intent = new Intent(MainActivity.this, CarritoActivity.class);
                intent.putStringArrayListExtra("nombres", listaNombres);
                intent.putExtra("precios", preciosArray);
                startActivityForResult(intent, REQUEST_CARRITO);
            }
        });

        tvSaludo.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                startActivity(new Intent(MainActivity.this, PerfilActivity.class));
            }
        });

        tvMisPedidos.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                startActivity(new Intent(MainActivity.this, PedidosActivity.class));
            }
        });

        cargarSaludo();
        cargarProductos();

        tvCerrarSesion.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                FirebaseAuth.getInstance().signOut();
                Toast.makeText(MainActivity.this, R.string.sesion_cerrada, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }

    private void cargarSaludo() {
        FirebaseUser usuario = FirebaseAuth.getInstance().getCurrentUser();
        if (usuario == null) {
            return;
        }

        tvSaludo.setText(getString(R.string.saludo_formato, usuario.getEmail()));

        FirebaseFirestore.getInstance().collection("usuarios").document(usuario.getUid()).get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (task.isSuccessful() && task.getResult().exists()) {
                            String nombre = task.getResult().getString("nombre");
                            if (nombre != null) {
                                tvSaludo.setText(getString(R.string.saludo_formato, nombre));
                            }
                        }
                    }
                });
    }

    private void cargarProductos() {
        FirebaseFirestore.getInstance().collection("productos").orderBy("orden").get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (!task.isSuccessful()) {
                            Toast.makeText(MainActivity.this, R.string.productos_error, Toast.LENGTH_SHORT).show();
                            return;
                        }

                        TextView[] nombres = {tvNombre1, tvNombre2, tvNombre3, tvNombre4};
                        TextView[] textosPrecio = {tvPrecio1, tvPrecio2, tvPrecio3, tvPrecio4};
                        NumberFormat formato = NumberFormat.getInstance(new Locale("es", "AR"));
                        ImageView[] fotos = {ivProducto1, ivProducto2, ivProducto3, ivProducto4};

                        int i = 0;
                        for (DocumentSnapshot producto : task.getResult().getDocuments()) {
                            if (i >= nombres.length) {
                                break;
                            }
                            String nombre = producto.getString("nombre");
                            Double precio = producto.getDouble("precio");
                            if (nombre != null && precio != null) {
                                nombres[i].setText(nombre);
                                precios[i] = precio;
                                textosPrecio[i].setText(getString(R.string.precio_formato, formato.format(precio)));
                                imagenes[i] = producto.getString("imagen");
                                if (imagenes[i] != null) {
                                    Glide.with(MainActivity.this)
                                            .load(imagenes[i])
                                            .placeholder(fotos[i].getDrawable())
                                            .into(fotos[i]);
                                }
                            }
                            i++;
                        }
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

        if (requestCode == REQUEST_CARRITO && resultCode == RESULT_OK && data != null) {
            ArrayList<String> nombres = data.getStringArrayListExtra("nombres");
            double[] precios = data.getDoubleArrayExtra("precios");

            llCarritoItems.removeAllViews();
            listaNombres.clear();
            listaPrecios.clear();
            totalPedido = 0;
            tvTotal.setText(getString(R.string.total_formato, totalPedido));

            if (nombres != null && precios != null) {
                for (int i = 0; i < nombres.size(); i++) {
                    agregarProducto(nombres.get(i), precios[i]);
                }
            }
        }
    }

    private void agregarProducto(String nombre, double precio) {
        TextView item = new TextView(this);
        item.setText(nombre + " - $" + precio);
        item.setPadding(0, 8, 0, 8);
        item.setTextColor(ContextCompat.getColor(this, R.color.blanco));
        llCarritoItems.addView(item);

        listaNombres.add(nombre);
        listaPrecios.add(precio);

        totalPedido = totalPedido + precio;
        tvTotal.setText(getString(R.string.total_formato, totalPedido));
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarSaludo();
    }
}
