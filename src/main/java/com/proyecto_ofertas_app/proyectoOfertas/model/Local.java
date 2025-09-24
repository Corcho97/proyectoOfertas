package com.proyecto_ofertas_app.proyectoOfertas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Local {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLocal;
    private String nombreLocal;
    private String cuit;
    private String email;
    private String direccion;
    private double coordLocalLat;
    private double coordLocalLng;
    private String horario;

    public Local(Long idLocal, String nombreLocal, String cuit, String email, String direccion, double coordLocalLat, double coordLocalLng, String horario) {
        this.idLocal = idLocal;
        this.nombreLocal = nombreLocal;
        this.cuit = cuit;
        this.email = email;
        this.direccion = direccion;
        this.coordLocalLat = coordLocalLat;
        this.coordLocalLng = coordLocalLng;
        this.horario = horario;
    }

    public Local () {

    }



    public void setIdLocal(Long idLocal) {
        this.idLocal = idLocal;
    }

    public Long getIdLocal() {
        return idLocal;
    }

    public String getNombreLocal() {
        return nombreLocal;
    }

    public void setNombreLocal(String nombreLocal) {
        this.nombreLocal = nombreLocal;
    }

    public String getCuit() {
        return cuit;
    }

    public void setCuit(String cuit) {
        this.cuit = cuit;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getCoordLocalLat() {
        return coordLocalLat;
    }

    public void setCoordLocalLat(double coordLocalLat) {
        this.coordLocalLat = coordLocalLat;
    }

    public double getCoordLocalLng() {
        return coordLocalLng;
    }

    public void setCoordLocalLng(double coordLocalLng) {
        this.coordLocalLng = coordLocalLng;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }


}
