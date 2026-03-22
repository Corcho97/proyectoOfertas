package com.proyecto_ofertas_app.proyectoOfertas.repository;

import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
