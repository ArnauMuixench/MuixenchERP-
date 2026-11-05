package com.projecte.configuracio.servei;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class ServeiJwt {
    @Value("${muixench-erp.api.jwt-secret}")
    private String clauSecreta;

    @Value("${muixench-erp.api.jwt-expiracio-ms}")
    private long jwtExpiracioMs;

    public String generarToken(UserDetails userDetails) {
        return generarToken(new HashMap<>(), userDetails);
    }

    public String generarToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        return Jwts.builder()
                .claims(extraClaims)
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + jwtExpiracioMs))
                .signWith(obtenirClauIniciSessio(), Jwts.SIG.HS256)
                .compact();
    }

    public String extreureNomUsuari(String token) {
        return obtenirPeticio(token, Claims::getSubject);
    }

    public String obtenirUsuari(String token) {
        return obtenirPeticio(token, Claims::getSubject);
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String nomUsuari = obtenirUsuari(token);
        return (nomUsuari.equals(userDetails.getUsername())) && !isTokenExpirat(token);
    }

    private boolean isTokenExpirat(String token) {
        return obtenirExpiracio(token).before(new Date());
    }

    private Date obtenirExpiracio(String token) {
        return obtenirPeticio(token, Claims::getExpiration);
    }


    private <T> T obtenirPeticio(String token, Function<Claims, T> ressolucionadorPeticions) {
        final Claims peticions = obtenirTotesLesPeticions(token);
        return ressolucionadorPeticions.apply(peticions);
    }

    private Claims obtenirTotesLesPeticions(String token) {
        return Jwts.parser()
                .verifyWith(obtenirClauIniciSessio())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    private SecretKey obtenirClauIniciSessio() {
        byte[] bytesClau = clauSecreta.getBytes();
        return Keys.hmacShaKeyFor(bytesClau);
    }
}
