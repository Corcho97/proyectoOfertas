package com.proyecto_ofertas_app.proyectoOfertas.dto;



import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LocResponse {
    //Para un response dto no hace falta poner filtros como en request
    private Double lat;
    private Double lng;
}
