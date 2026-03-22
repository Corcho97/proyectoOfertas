package com.proyecto_ofertas_app.proyectoOfertas.dto;


import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class OfertaResponse {

    //Atributos de la oferta
    private String nombreProducto;
    private Double precioProducto;
    private String descripcion;
    private LocalDateTime fechaLimite;
    private String urlImagen;

    //Atributos del local que publico la oferta
    private String nombreLocal;
    private String direccion;
    private Double coordLocalLat;
    private Double coordLocalLng;
    private String horario;
}
