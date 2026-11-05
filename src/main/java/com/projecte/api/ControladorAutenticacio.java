package com.projecte.api;

import com.projecte.configuracio.servei.ServeiJwt;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class ControladorAutenticacio {
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final ServeiJwt serveiJwt;

    public ControladorAutenticacio(
            AuthenticationManager authenticationManager,
            UserDetailsService userDetailsService,
            ServeiJwt serveiJwt) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.serveiJwt = serveiJwt;
    }

    @PostMapping("/login")
    public ResponseEntity<?> iniciSessio(@RequestBody SolicitudIniciSessio solicitud) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(solicitud.getNomUsuari(), solicitud.getContrassenya())
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwtToken = serveiJwt.generarToken(userDetails);

        Map<String, String> resposta = new HashMap<>();
        resposta.put("token", jwtToken);
        resposta.put("nom_usuari", userDetails.getUsername());

        return ResponseEntity.ok(resposta);
    }
}
