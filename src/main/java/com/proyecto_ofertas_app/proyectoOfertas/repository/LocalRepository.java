package com.proyecto_ofertas_app.proyectoOfertas.repository;


import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocalRepository extends JpaRepository<Local, Long> {

    Optional<Local> findByCuit (String cuit);

    void deleteByCuit(String cuit);
}
