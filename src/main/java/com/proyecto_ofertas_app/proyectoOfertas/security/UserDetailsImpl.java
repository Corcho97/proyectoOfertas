package com.proyecto_ofertas_app.proyectoOfertas.security;

import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class UserDetailsImpl implements UserDetails {



    private Long idUsuario;
    private String email;
    private String password;
    private boolean enabled;
    private Collection<? extends GrantedAuthority> authorities;


    public UserDetailsImpl (Long idUsuario, String email, String password, boolean enabled,  Collection<? extends GrantedAuthority> authorities) {
    this.idUsuario = idUsuario;
    this.email = email;
    this.password = password;
    this.enabled = enabled;
    this.authorities = authorities;
    }

    public static UserDetailsImpl build (User user) {
        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getNombreRol()))
                .collect(Collectors.toList());

        return new UserDetailsImpl(user.getIdUsuario(), user.getEmail(), user.getPassword(),user.isEnabled(), authorities);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }
}
