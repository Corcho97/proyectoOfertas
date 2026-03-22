package com.proyecto_ofertas_app.proyectoOfertas.service.cliente;
import com.proyecto_ofertas_app.proyectoOfertas.dto.ClienteRequest;
import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;

import java.util.List;
import java.util.Optional;

public interface ClienteService {

    //Crear
    Cliente crearCliente (ClienteRequest request, UserDetailsImpl userDetails);
    //Modificacion parcial
    Optional<Cliente> patchCliente (Long idCliente,Cliente modCliente);
    //Eliminacion soft
    void desactivarCliente (Long idCliente);
    //Ver
    List<Cliente> verClientes ();
}
