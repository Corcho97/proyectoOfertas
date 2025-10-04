package com.proyecto_ofertas_app.proyectoOfertas.service.oferta;

import com.proyecto_ofertas_app.proyectoOfertas.model.Oferta;

import java.util.List;
import java.util.Optional;

public interface OfertaService {


    //Crear
    Oferta crearOferta (Oferta oferta);
    //modificacion parcial
    Optional<Oferta> patchOferta(long idOferta, Oferta nuevaOferta);
    //eliminar
    void eliminarOferta (long idOferta);
    //ver
    List<Oferta> verOferta (Oferta oferta);
}

