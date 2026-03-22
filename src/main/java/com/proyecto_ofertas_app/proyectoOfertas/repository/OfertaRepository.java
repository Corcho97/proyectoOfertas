package com.proyecto_ofertas_app.proyectoOfertas.repository;

import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.Oferta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;


public interface OfertaRepository extends JpaRepository <Oferta, Long> {

    List<Oferta> findByFechaLimiteAfter (LocalDateTime fechaLimite);
}
