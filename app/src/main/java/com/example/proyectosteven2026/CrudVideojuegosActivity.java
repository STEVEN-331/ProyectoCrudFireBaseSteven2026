package com.example.proyectosteven2026;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectosteven2026.clases.Videojuego;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class CrudVideojuegosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VideojuegoAdapter adapter;

    private List<Videojuego> lista;
    private List<Videojuego> listaCompleta;

    private DatabaseReference dbRef;
    private EditText etBuscar;
    private Button btnInsertar;
    private Button btnVolverLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crud_videojuegos);

        recyclerView = findViewById(R.id.recyclerVideojuegos);
        etBuscar = findViewById(R.id.etBuscar);
        btnInsertar = findViewById(R.id.btnInsertar);
        btnVolverLogin = findViewById(R.id.btnVolverLogin);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        lista = new ArrayList<>();
        listaCompleta = new ArrayList<>();

        adapter = new VideojuegoAdapter(lista);
        recyclerView.setAdapter(adapter);

        dbRef = FirebaseDatabase.getInstance().getReference("videojuegos");

        // CARGAR DATOS EN TIEMPO REAL
        dbRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                lista.clear();
                listaCompleta.clear();

                for (DataSnapshot ds : snapshot.getChildren()) {
                    Videojuego v = ds.getValue(Videojuego.class);
                    if (v != null) {
                        lista.add(v);
                        listaCompleta.add(v);
                    }
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
            }
        });

        // BOTÓN INSERTAR
        btnInsertar.setOnClickListener(view -> {
            Intent intent = new Intent(CrudVideojuegosActivity.this, InsertEditVideojuegoActivity.class);
            startActivity(intent);
        });

        // BOTÓN SALIR (VOLVER AL LOGIN)
        btnVolverLogin.setOnClickListener(v -> {
            Intent intent = new Intent(CrudVideojuegosActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        // BUSCADOR
        etBuscar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrar(s.toString());
            }
        });
    }

    private void filtrar(String texto) {

        lista.clear();

        if (texto.isEmpty()) {
            lista.addAll(listaCompleta);
        } else {
            for (Videojuego v : listaCompleta) {
                if (v.getTitulo().toLowerCase().contains(texto.toLowerCase())
                        || v.getId().toLowerCase().contains(texto.toLowerCase())) {
                    lista.add(v);
                }
            }
        }

        adapter.notifyDataSetChanged();
    }
}