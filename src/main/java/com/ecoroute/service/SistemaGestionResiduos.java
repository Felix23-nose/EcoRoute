package com.ecoroute.service;

import com.ecoroute.model.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaGestionResiduos {

    private List<Vehiculo> vehiculos;
    private List<Contenedor> contenedores;
    private List<Ruta> rutas;
    private List<Operario> operarios;

    public SistemaGestionResiduos() {
        this.vehiculos = new ArrayList<>();
        this.contenedores = new ArrayList<>();
        this.rutas = new ArrayList<>();
        this.operarios = new ArrayList<>();
    }

    // TODO: métodos de gestión (registrar vehículo, contenedor, ruta, etc.)
}
