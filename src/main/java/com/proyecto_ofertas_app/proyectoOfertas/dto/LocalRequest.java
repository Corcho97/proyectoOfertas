package com.proyecto_ofertas_app.proyectoOfertas.dto;

import lombok.Data;

@Data
public class LocalRequest {
        private String nombreLocal;
        private String dniLocal;
        private String direccion;
        private Double coordLocalLat;
        private Double coordLocalLng;
        private String horario;
}
