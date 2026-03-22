package com.proyecto_ofertas_app.proyectoOfertas.service.geo;

import com.proyecto_ofertas_app.proyectoOfertas.dto.LocRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.LocResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;

import java.util.Optional;

public interface LocationService {

    //Usamos void para el local ya que suponemos que sera un luga fijo y solo necesita registrar el lugar
    void actualizarUbicacionLocal (LocRequest locRequest, UserDetailsImpl userDetails);

    //El tipo de dato que usamos es LocResponse para poder retornar el DTO al front
    LocResponse actualizarUbicacionCliente (LocRequest locRequest, UserDetailsImpl userDetails);
}
