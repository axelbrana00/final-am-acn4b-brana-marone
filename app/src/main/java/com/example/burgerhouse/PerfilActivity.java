package com.example.burgerhouse;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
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
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

public class PerfilActivity extends AppCompatActivity {

    TextView tvPerfilEmail;
    EditText etPerfilNombre;
    Button btnGuardarPerfil, btnVolverPerfil;
    FirebaseUser usuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        usuario = FirebaseAuth.getInstance().getCurrentUser();
        if (usuario == null) {
            finish();
            return;
        }

        tvPerfilEmail = findViewById(R.id.tvPerfilEmail);
        etPerfilNombre = findViewById(R.id.etPerfilNombre);
        btnGuardarPerfil = findViewById(R.id.btnGuardarPerfil);
        btnVolverPerfil = findViewById(R.id.btnVolverPerfil);

        tvPerfilEmail.setText(usuario.getEmail());

        cargarNombre();

        btnGuardarPerfil.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                guardarNombre();
            }
        });

        btnVolverPerfil.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View v) {
                finish();
            }
        });
    }

    private void cargarNombre() {
        FirebaseFirestore.getInstance().collection("usuarios").document(usuario.getUid()).get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (task.isSuccessful() && task.getResult().exists()) {
                            String nombre = task.getResult().getString("nombre");
                            if (nombre != null) {
                                etPerfilNombre.setText(nombre);
                            }
                        }
                    }
                });
    }

    private void guardarNombre() {
        String nombre = etPerfilNombre.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(PerfilActivity.this, R.string.perfil_nombre_vacio, Toast.LENGTH_SHORT).show();
            return;
        }

        Map<String, Object> datos = new HashMap<>();
        datos.put("nombre", nombre);
        datos.put("email", usuario.getEmail());

        FirebaseFirestore.getInstance().collection("usuarios").document(usuario.getUid())
                .set(datos, SetOptions.merge())
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            Toast.makeText(PerfilActivity.this, R.string.perfil_guardado, Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(PerfilActivity.this, R.string.perfil_error, Toast.LENGTH_SHORT).show();
                        }
                    }
                });
    }
}
