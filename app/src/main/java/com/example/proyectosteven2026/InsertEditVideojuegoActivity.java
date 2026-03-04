package com.example.proyectosteven2026;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.proyectosteven2026.clases.Videojuego;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class InsertEditVideojuegoActivity extends AppCompatActivity {

    private EditText etId, etTitulo, etDescripcion, etPlataforma, etPrecio, etImagen;
    private Button btnGuardar, btnVolver;
    private DatabaseReference dbRef;
    private Videojuego videojuegoEditar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insert_edit_videojuego);

        etId = findViewById(R.id.etId);
        etTitulo = findViewById(R.id.etTitulo);
        etDescripcion = findViewById(R.id.etDescripcion);
        etPlataforma = findViewById(R.id.etPlataforma);
        etPrecio = findViewById(R.id.etPrecio);
        etImagen = findViewById(R.id.etImagen);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVolver = findViewById(R.id.btnVolver);

        dbRef = FirebaseDatabase.getInstance().getReference("videojuegos");

        // BOTÓN VOLVER
        btnVolver.setOnClickListener(v -> finish());

        // SI VIENE PARA EDITAR
        videojuegoEditar = (Videojuego) getIntent().getSerializableExtra("videojuego");

        if (videojuegoEditar != null) {
            etId.setText(videojuegoEditar.getId());
            etId.setEnabled(false);
            etTitulo.setText(videojuegoEditar.getTitulo());
            etDescripcion.setText(videojuegoEditar.getDescripcion());
            etPlataforma.setText(videojuegoEditar.getPlataforma());
            etPrecio.setText(String.valueOf(videojuegoEditar.getPrecio()));
            etImagen.setText(videojuegoEditar.getImagenUrl());
        }

        btnGuardar.setOnClickListener(v -> guardarVideojuego());
    }

    private void guardarVideojuego() {

        String id = etId.getText().toString().trim();
        String titulo = etTitulo.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String plataforma = etPlataforma.getText().toString().trim();
        String precioTxt = etPrecio.getText().toString().trim();
        String imagen = etImagen.getText().toString().trim();

        if (id.isEmpty() || titulo.isEmpty() || descripcion.isEmpty()
                || plataforma.isEmpty() || precioTxt.isEmpty()) {

            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        double precio;

        try {
            precio = Double.parseDouble(precioTxt);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Precio inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        Videojuego videojuegoNuevo =
                new Videojuego(id, titulo, descripcion, plataforma, precio, imagen);

        // 🔥 GUARDA ONLINE Y OFFLINE
        dbRef.child(id).setValue(videojuegoNuevo);

        Toast.makeText(this,
                "Guardado correctamente (se sincroniza si no hay internet)",
                Toast.LENGTH_SHORT).show();

        // 🔥 SIEMPRE VUELVE ATRÁS
        finish();
    }
}