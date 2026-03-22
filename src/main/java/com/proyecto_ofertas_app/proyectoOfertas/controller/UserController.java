package com.proyecto_ofertas_app.proyectoOfertas.controller;

import com.proyecto_ofertas_app.proyectoOfertas.dto.UserRequest;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.user.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/usuario")
public class UserController {


private final UserService userService;


public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> crearUsuario(@RequestBody UserRequest request) {
    User nuevoUser = userService.crearUsuario(request.getEmail(), request.getPassword(),request.getRol());
    return ResponseEntity.ok().body(nuevoUser);
    }

    @GetMapping("/{email}")
    public ResponseEntity<User> getUsuario(@PathVariable String email) {
    return userService.findByEmail(email)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

}
