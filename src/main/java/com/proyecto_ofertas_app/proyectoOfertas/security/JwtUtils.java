package com.proyecto_ofertas_app.proyectoOfertas.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;


//Esta notacion es para decir que Spring que esta clase es un componente que puede gestionar el
//se puede inyectar en otras clases
@Component
public class JwtUtils {


    //Lee el valor desde application.yml para no hardcodear la clave secreta en el codigo
    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private int jwtExpiration;

    //genera el token JWT, compuesto por 3 partes
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername())//Subjet (quien es) en este caso es el email del usuario
                .issuedAt(new Date())//issuedAt (cuando se genero)
                .expiration(new Date(System.currentTimeMillis() + jwtExpiration))//expiration (Cuando vence)
                .signWith(getSigningKey()) //SignWith (Firma del token)
                .compact();
    }

    //una vez generado el token extrae el email que esta adentro
    public String getEmailFromToken(String token) {
        return getClaims(token).getSubject();
    }

    //verifica que el token sea valido, no este vencido y que la firma sea correcta
    public boolean validateToken(String token) {
        try {
            //el metodo getClaims abre el token y extrae la informacion
            getClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    //convierte la clave de texto a formato criptografico
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

}
