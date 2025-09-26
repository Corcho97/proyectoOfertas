package com.proyecto_ofertas_app.proyectoOfertas.repository;

import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    //Busqueda por Dni, Se usa "Optional" Por si el Dni buscado no existe
    Optional<Cliente> findByDni (String dni);
    //Busqueda por Dni
    void deleteByDni (String dni);


}
//*// Buscar por nombre exacto
//    List<Cliente> findByNombre(String nombre);
//
//    // Buscar por email
//    Optional<Cliente> findByEmail(String email);
//
//    // Buscar clientes cuyo nombre empiece con algo
//    List<Cliente> findByNombreStartingWith(String prefijo);
//
//    // Buscar clientes por nombre ignorando mayúsculas/minúsculas
//    List<Cliente> findByNombreIgnoreCase(String nombre);
//
//    // Buscar por nombre y email a la vez
//    Optional<Cliente> findByNombreAndEmail(String nombre, String email);
//}*//

/* busquedas segun necesitemos

  // Buscar por nombre exacto
    List<Cliente> findByNombre(String nombre);

    // Buscar por email
    Optional<Cliente> findByEmail(String email);

    // Buscar clientes cuyo nombre empiece con algo
    List<Cliente> findByNombreStartingWith(String prefijo);

    // Buscar clientes por nombre ignorando mayúsculas/minúsculas
    List<Cliente> findByNombreIgnoreCase(String nombre);

    // Buscar por nombre y email a la vez
    Optional<Cliente> findByNombreAndEmail(String nombre, String email);
}*/