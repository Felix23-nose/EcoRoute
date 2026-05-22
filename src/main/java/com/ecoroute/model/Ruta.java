package com.ecoroute.model;

import java.util.ArrayList;
import java.util.List;

public class Ruta {

    private String id;
    private double distanciaKm;
    private int duracionMin;

    private List<PuntoRecogida> puntos;

    public Ruta(String id, double distanciaKm, int duracionMin) {
        this.id = id;
        this.distanciaKm = distanciaKm;
        this.duracionMin = duracionMin;
        this.puntos = new ArrayList<>();
    }

    // TODO: métodos para gestionar puntos
}
