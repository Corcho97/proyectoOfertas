package com.proyecto_ofertas_app.proyectoOfertas.service.OfertaGuardada;

import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.OfertaGuardada;
import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaGuardadaRequest;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;

import java.util.List;


    public interface OfertaGuardadaService {
        OfertaGuardada guardarOferta(OfertaGuardadaRequest request);
        boolean eliminarOfertaGuardada(Long idOfertaGuardada);
        List<OfertaResponse> verOfertasActivasDeCliente(UserDetailsImpl userDetails);
    }

