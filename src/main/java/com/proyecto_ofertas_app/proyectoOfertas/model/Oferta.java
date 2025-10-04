package com.proyecto_ofertas_app.proyectoOfertas.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Oferta {
    //generacion automatica de ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idOferta;
    private String nombreProducto;
    private Double precioProducto;
    private String descripcion;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaLimite;
    private String urlImagen;



    //Especificacion de union muchos a uno
    @ManyToOne
    //union de tablas, por medio del objeto de tipo "Local"
    @JoinColumn(name = "idLocal", nullable = false)
    private Local local;

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public Double getPrecioProducto() {
        return precioProducto;
    }

    public void setPrecioProducto(Double precioProducto) {
        this.precioProducto = precioProducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(LocalDateTime fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public Local getLocal() {
        return local;
    }

    public void setLocal(Local local) {
        this.local = local;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }
}

