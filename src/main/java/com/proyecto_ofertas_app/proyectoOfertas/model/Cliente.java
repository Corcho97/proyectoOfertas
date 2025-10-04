package com.proyecto_ofertas_app.proyectoOfertas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;
    private String nombreCliente;
    private String dni;
    private String email;
    private double coordUsuarioLat;
    private double coordUsuarioLng;
    private LocalDateTime fechaCreacion;
    private String contraseñaCliente;

    public Cliente (Long idCliente, String nombreCliente, String dni, String email, double coordUsuarioLat, double coordUsuarioLng, LocalDateTime fechaCreacion, String contraseñaCliente) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.dni = dni;
        this.email = email;
        this.coordUsuarioLat = coordUsuarioLat;
        this.coordUsuarioLng = coordUsuarioLng;
        this.fechaCreacion = fechaCreacion;
        this.contraseñaCliente = contraseñaCliente;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getCoordUsuarioLat() {
        return coordUsuarioLat;
    }

    public void setCoordUsuarioLat(double coordUsuarioLat) {
        this.coordUsuarioLat = coordUsuarioLat;
    }

    public double getCoordUsuarioLng() {
        return coordUsuarioLng;
    }

    public void setCoordUsuarioLng(double coordUsuarioLng) {
        this.coordUsuarioLng = coordUsuarioLng;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }


    public void setContraseña(String contraseñaCliente) {
        this.contraseñaCliente = contraseñaCliente;
    }
}
