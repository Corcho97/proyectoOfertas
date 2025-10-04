package com.proyecto_ofertas_app.proyectoOfertas.service.cliente;
import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteService {

    //Crear
    Cliente crearCliente (Cliente cliente);
    //Modificacion parcial
    Optional<Cliente> patchCliente (Long idCliente,Cliente modCliente);
    //Eliminar
    void eliminarCliente (String dni);
    //Ver
    List<Cliente> verClientes ();
}
