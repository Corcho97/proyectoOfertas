package com.proyecto_ofertas_app.proyectoOfertas.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table (name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_usuario")
    private Long idUsuario;
    @Column (nullable = false, unique = true)
    private String email;
    @Column (nullable = false)
    private String password;
    private boolean enabled = true;
    @OneToOne (mappedBy = "user")
    private Cliente cliente;
    @OneToOne (mappedBy = "user")
    private Local local;

    //no es necesario el constructor con parametros pero es buena practica
    public User (String email, String password, boolean enabled) {
        this.email = email;
        this.password = password;
        this.enabled = enabled;
    }
//este constructor vacio si y lo utiliza el orm
    public User() {

    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    //Las relaciones entre tablas van como un atributo mas
    //Debemos declarar la relacion de esta entidad con la otra
    @ManyToMany(fetch = FetchType.LAZY)
    //Esta anotacion dice que la tabla intermedia se llamara user_roles
    @JoinTable(
            name = "user_roles",
            //Aqui declaramos el id desde donde parte la relacion
            //En sql = FOREIGN KEY (id_usuario) REFERENCES users(id_usuario)
            joinColumns = @JoinColumn (name = "id_usuario"),
            //este es el id apuntado
            inverseJoinColumns = @JoinColumn (name = "id_rol")
    )

    //Este es el atributo propiamente dicho para los roles
    //En la clase Role cuando haga el "ManytoMany" debe ir el nombre de este atributo

    private Set<Role> roles = new HashSet<>();

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

}
