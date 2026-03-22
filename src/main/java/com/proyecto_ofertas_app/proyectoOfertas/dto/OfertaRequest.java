package com.proyecto_ofertas_app.proyectoOfertas.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class OfertaRequest {
    private String nombreProducto;
    private Double precioProducto;
    private String descripcion;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaLimite;
    private String urlImagen;
    private Long idLocal;
}
