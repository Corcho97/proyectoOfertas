package com.proyecto_ofertas_app.proyectoOfertas.service;

import com.proyecto_ofertas_app.proyectoOfertas.model.Local;

import java.util.List;
import java.util.Optional;

public interface LocalService {

    //Crear
    Local crearLocal (Local local);
    //Modificar
    Optional<Local> modificarLocal (String cuit);
    //Eliminar
    void eliminarLocal (String cuit);
    //Ver
    List<Local> verLocales();

}
