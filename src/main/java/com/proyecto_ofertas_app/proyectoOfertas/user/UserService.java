package com.proyecto_ofertas_app.proyectoOfertas.user;

import com.proyecto_ofertas_app.proyectoOfertas.model.User;

import java.util.Optional;

public interface UserService  {

    User crearUsuario(String email, String password, String rol);

    Optional<User> findByEmail(String email);

}
