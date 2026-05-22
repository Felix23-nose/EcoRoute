package com.ecoroute.model;

/**
 * Clase base para usuarios del sistema.
 */
public abstract class Usuario {

    protected String id;
    protected String nombre;

    public Usuario(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // TODO: getters y setters
}
