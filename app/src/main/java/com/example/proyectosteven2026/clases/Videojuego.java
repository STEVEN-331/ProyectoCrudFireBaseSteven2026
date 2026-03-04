package com.example.proyectosteven2026.clases;

import java.io.Serializable;

public class Videojuego implements Serializable {

    private String id;
    private String titulo;
    private String descripcion;
    private String plataforma;
    private double precio;
    private String imagenUrl;

    public Videojuego() { }

    public Videojuego(String id, String titulo, String descripcion,
                      String plataforma, double precio, String imagenUrl) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.plataforma = plataforma;
        this.precio = precio;
        this.imagenUrl = imagenUrl;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }
}
