package com.ecoroute.model;

import java.util.ArrayList;
import java.util.List;

public class Vehiculo {

    private String id;
    private String matricula;
    private double capacidadKg;
    private boolean activo;

    private List<Ruta> rutas;

    public Vehiculo(String id, String matricula, double capacidadKg) {
        this.id = id;
        this.matricula = matricula;
        this.capacidadKg = capacidadKg;
        this.activo = true;
        this.rutas = new ArrayList<>();
    }

    // TODO: getters, setters y métodos
}
