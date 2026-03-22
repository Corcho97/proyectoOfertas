package com.proyecto_ofertas_app.proyectoOfertas.dto;

public class ClienteRequest {
    private String email;
    private String password;
    private String nombreCliente;
    private String dni;
    private Double coordUsuarioLat;
    private Double coordUsuarioLng;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public Double getCoordUsuarioLat() { return coordUsuarioLat; }
    public void setCoordUsuarioLat(Double coordUsuarioLat) { this.coordUsuarioLat = coordUsuarioLat; }
    public Double getCoordUsuarioLng() { return coordUsuarioLng; }
    public void setCoordUsuarioLng(Double coordUsuarioLng) { this.coordUsuarioLng = coordUsuarioLng; }
}

