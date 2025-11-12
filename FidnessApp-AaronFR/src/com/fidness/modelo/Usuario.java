package com.fidness.modelo;

public class Usuario {
    private int id;
    private String nombreUsuario;
    private String passwordHash;

    public Usuario(int id, String nombreUsuario, String passwordHash) {
        this.id = id;
        this.nombreUsuario = nombreUsuario;
        this.passwordHash = passwordHash;
    }

    public int getId() {
        return id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
}