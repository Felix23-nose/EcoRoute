package com.ecoroute.model;

import java.util.ArrayList;
import java.util.List;

public class PuntoRecogida {

    private String id;
    private String direccion;
    private String coordenadas;

    private List<Contenedor> contenedores;

    public PuntoRecogida(String id, String direccion, String coordenadas) {
        this.id = id;
        this.direccion = direccion;
        this.coordenadas = coordenadas;
        this.contenedores = new ArrayList<>();
    }

    // TODO: métodos para gestionar contenedores
}

