package com.proyecto_ofertas_app.proyectoOfertas.service;
import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteService {

    //Crear
    Cliente crearCliente (Cliente cliente);
    //Modificar
    Optional<Cliente> modificarCliente (String dni);
    //Eliminar
    void eliminarCliente (String dni);
    //Ver
    List<Cliente> verClientes ();
}
