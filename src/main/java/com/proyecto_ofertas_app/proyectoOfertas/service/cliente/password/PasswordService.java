package com.proyecto_ofertas_app.proyectoOfertas.service.cliente.password;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordService {

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

}

//falta agregar metodo para codificar la contraseña
