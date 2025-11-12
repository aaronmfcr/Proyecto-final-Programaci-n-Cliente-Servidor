package com.fidness.modelo;

public class Ejercicio {
    private int id;
    private String nombre;
    private String categoria;
    private String descripcionEjecucion;

    public Ejercicio(int id, String nombre, String categoria, String descripcionEjecucion) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcionEjecucion = descripcionEjecucion;
    }

    public String mostrarDetalles() {
        return "Categoría: " + categoria + "\n"
             + "Descripción:\n" + descripcionEjecucion;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }
    
    public int getId() {
        return id;
    }
    
    @Override
    public String toString() {
        return this.nombre + " (" + this.categoria + ")";
    }
}