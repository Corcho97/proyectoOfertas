package com.proyecto_ofertas_app.proyectoOfertas.service.local;

import com.proyecto_ofertas_app.proyectoOfertas.dto.LocalRequest;
import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;

import java.util.List;
import java.util.Optional;

public interface LocalService {

    //Crear
    Local crearLocal(LocalRequest request, UserDetailsImpl user);
    //Modificacion parcial
    Optional<Local> modificarLocal (Long idLocal, Local modLocal);
    //Eliminar
    boolean eliminarLocal (Long idLocal);
    //Ver
    List<Local> verLocales();

}
