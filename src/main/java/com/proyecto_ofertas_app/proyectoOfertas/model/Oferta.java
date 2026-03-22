package com.proyecto_ofertas_app.proyectoOfertas.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table (name = "ofertas")
public class Oferta {
    //generacion automatica de ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOferta;
    private String nombreProducto;
    private Double precioProducto;
    private String descripcion;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaLimite;
    private String urlImagen;

    //Especificacion de union muchos a uno
    //Muchas Of para un Local
    @ManyToOne
    //union de tablas, por medio del objeto de tipo "Local"
    //el join se realiza con el "id_local" tal cual esta en sql
    @JoinColumn(name = "id_local", nullable = false)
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

    public Long getIdOferta() {
        return idOferta;
    }

    public void setIdOferta(Long idOferta) {
        this.idOferta = idOferta;
    }



}

//oferta.getLocal().getNombre(); // acceder al nombre del local
//oferta.setLocal(unLocal);      // asignar un local a la oferta