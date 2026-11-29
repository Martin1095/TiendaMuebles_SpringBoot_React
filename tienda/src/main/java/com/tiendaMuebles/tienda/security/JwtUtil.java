package com.tiendaMuebles.tienda.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import io.jsonwebtoken.security.Keys;

@Component 
public class JwtUtil {
    private final SecretKey key;
    private final long expiracionMs = 1000L * 60 * 60;

    public JwtUtil(@Value("${jwt.secret}") String secret){
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generarToken(String correo, String rol){
        Date ahora = new Date();
        return Jwts.builder()
            .subject(correo)
            .claim("rol", rol)
            .issuedAt(ahora)
            .expiration(new Date(ahora.getTime() + expiracionMs))
            .signWith(key)
            .compact();
    }

    public Claims leerToken(String token){
        return Jwts.parser().verifyWith(key).build()
            .parseSignedClaims(token).getPayload();
    }
}