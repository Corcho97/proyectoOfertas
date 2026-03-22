package com.proyecto_ofertas_app.proyectoOfertas.repository;

import com.proyecto_ofertas_app.proyectoOfertas.model.OfertaGuardada;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;


    public interface OfertaGuardadaRepository extends JpaRepository<OfertaGuardada, Long> {
        List<OfertaGuardada> findByClienteIdClienteAndOfertaFechaLimiteAfter(Long idCliente, LocalDateTime fechaLimite);
    }

