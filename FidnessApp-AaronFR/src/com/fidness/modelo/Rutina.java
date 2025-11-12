package com.fidness.modelo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Rutina {
    private int id;
    private String nombre;
    private Date fechaCreacion;
    private List<Ejercicio> ejercicios;
    private Usuario usuario;

    public Rutina(int id, String nombre, Usuario usuario) {
        this.id = id;
        this.nombre = nombre;
        this.usuario = usuario;
        this.fechaCreacion = new Date();
        this.ejercicios = new ArrayList<>();
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        this.ejercicios.add(ejercicio);
    }

    public String getNombre() {
        return nombre;
    }

    public Usuario getUsuario() {
        return usuario;
    }
    
    public List<Ejercicio> getEjercicios() {
        return ejercicios;
    }
    
    @Override
    public String toString() {
        return this.nombre + " (Creada por: " + this.usuario.getNombreUsuario() + ")";
    }
}