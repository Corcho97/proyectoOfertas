package com.proyecto_ofertas_app.proyectoOfertas.repository;

import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
