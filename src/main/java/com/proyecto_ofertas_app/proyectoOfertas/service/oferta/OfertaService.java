package com.proyecto_ofertas_app.proyectoOfertas.service.oferta;

import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.Oferta;

import java.util.List;
import java.util.Optional;

public interface OfertaService {


    //Crear
    Oferta crearOferta(OfertaRequest request);
    //modificacion parcial
    Optional<Oferta> patchOferta(Long idOferta, Oferta modOferta);
    //eliminar
    boolean eliminarOferta (Long idOferta);
    //ver
    List<Oferta> verOferta ();

    //Buscar por fecha activa
    List<OfertaResponse> buscarOfertaActiva ();

}

