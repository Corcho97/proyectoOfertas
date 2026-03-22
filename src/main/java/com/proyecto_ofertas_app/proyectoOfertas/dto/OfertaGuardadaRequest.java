package com.proyecto_ofertas_app.proyectoOfertas.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class OfertaGuardadaRequest {
    private Long idCliente;
    private Long idOferta;
}
