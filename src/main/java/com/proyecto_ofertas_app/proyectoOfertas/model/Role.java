package com.proyecto_ofertas_app.proyectoOfertas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;

import java.util.Set;

@Entity
@Table (name = "roles")
@Getter
public class Role {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id_rol")
    private Long idRol;
    @Column (name = "nombre_rol", nullable = false, unique = true)
    private String nombreRol;

    @ManyToMany (mappedBy = "roles")
    @JsonIgnore
    private Set<User> users;
}
