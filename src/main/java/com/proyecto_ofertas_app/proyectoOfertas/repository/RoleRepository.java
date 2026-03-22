package com.proyecto_ofertas_app.proyectoOfertas.repository;

import com.proyecto_ofertas_app.proyectoOfertas.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByNombreRol(String nombreRol);
}
