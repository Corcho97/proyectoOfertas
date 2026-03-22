package com.proyecto_ofertas_app.proyectoOfertas.repository;


import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocalRepository extends JpaRepository<Local, Long> {

    /*Spring Data genera la query
     automáticamente por el nombre del método findByUser se traduce a SELECT * FROM locales WHERE id_usuario = ?*/
    Optional<Local> findByUser(User user);

}
