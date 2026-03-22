package com.proyecto_ofertas_app.proyectoOfertas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


import java.time.LocalDateTime;

@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_cliente")
    private Long idCliente;

    @Column (name = "nombre_cliente")
    private String nombreCliente;

    private String dni;

    @Column (name = "coord_usuario_lat")
    private Double coordClienteLat;

    @Column (name = "coord_usuario_lng")
    private Double coordClienteLng;

    @Column (name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "id_usuario",nullable = false, unique = true)
    @JsonIgnore
    private User user;


    public Cliente (Long idCliente, String nombreCliente, String dni, Double coordClienteLat, Double coordClienteLng, LocalDateTime fechaCreacion) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.dni = dni;
        this.coordClienteLat = coordClienteLat;
        this.coordClienteLng = coordClienteLng;
        this.fechaCreacion = fechaCreacion;
    }

    public Cliente () {
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Double getCoordClienteLat() {
        return coordClienteLat;
    }

    public void setCoordClienteLat(Double coordClienteLat) {
        this.coordClienteLat = coordClienteLat;
    }

    public Double getCoordClienteLng() {
        return coordClienteLng;
    }

    public void setCoordClienteLng(Double coordClienteLng) {
        this.coordClienteLng = coordClienteLng;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }




}
