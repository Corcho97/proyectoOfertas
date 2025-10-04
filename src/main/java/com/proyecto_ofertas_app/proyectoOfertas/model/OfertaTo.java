package com.proyecto_ofertas_app.proyectoOfertas.model;

import com.proyecto_ofertas_app.proyectoOfertas.repository.OfertaToRepository;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class OfertaTo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOfertaTo;

    @ManyToOne
    @JoinColumn(name = "idCliente", nullable = false)
    Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "idOferta", nullable = false)
    Oferta oferta;

    private Integer cantidad;

    private LocalDateTime fechaCompra;


}
