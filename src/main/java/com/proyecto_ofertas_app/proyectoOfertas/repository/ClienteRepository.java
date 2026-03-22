package com.proyecto_ofertas_app.proyectoOfertas.repository;

import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository <Cliente, Long> {

    Optional<Cliente> findByNombreCliente(String nombreCliente);
    //Busqueda por Dni, Se usa "Optional" Por si el Dni buscado no existe
    Optional<Cliente> findByDni (String dni);

    //Al tener asociado User a la entidad Cliente podemos usarlo
    Optional<Cliente> findByUserEmail (String Email);

    Optional<Cliente> findByUser (User user);
}
