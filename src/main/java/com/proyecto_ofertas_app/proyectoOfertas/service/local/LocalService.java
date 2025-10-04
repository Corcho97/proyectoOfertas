package com.proyecto_ofertas_app.proyectoOfertas.service.local;

import com.proyecto_ofertas_app.proyectoOfertas.model.Local;

import java.util.List;
import java.util.Optional;

public interface LocalService {

    //Crear
    Local crearLocal (Local local);
    //Modificacion parcial
    Optional<Local> modificarLocal (String cuit, Local modLocal);
    //Eliminar
    void eliminarLocal (String cuit);
    //Ver
    List<Local> verLocales();

}
