package com.projecte.api;

import com.projecte.classes.Usuari;
import com.projecte.configuracio.repositoris.UsuariRepository;
import com.projecte.configuracio.servei.ServeiUsuari;
import com.projecte.configuracio.servei.excepcions.usu.UsuariNulException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/usuaris")
public class ControladorUsuaris {
    private final ServeiUsuari serveiUsuari;
    private final UsuariRepository usuariRepository;

    public ControladorUsuaris(ServeiUsuari serveiUsuari, UsuariRepository usuariRepository) {
        this.serveiUsuari = serveiUsuari;
        this.usuariRepository = usuariRepository;
    }

    private Usuari obtenirUsuariDeToken(Authentication authentication) {
        String nomUsuari = authentication.getName();
        return usuariRepository.findByNomUsuari(nomUsuari).orElseThrow(() -> new UsuariNulException("Usuari no trobat a la base de dades"));
    }

    @GetMapping("/me")
    public ResponseEntity<?> obtenirPerfilActual(Authentication authentication) {
        Usuari actual = obtenirUsuariDeToken(authentication);
        String rolString = actual.getRol().toString();

        return ResponseEntity.ok(Map.of(
                "id", actual.getId(),
                "nomUsuari", actual.getNomUsuari(),
                "correu", actual.getCorreuElectronic(),
                "rol", actual.getRol(),
                "esAdmin", actual.esAdmin()
        ));
    }

    @PutMapping("/me/nom")
    public ResponseEntity<?> canviarNom(@RequestBody Map<String, String> payload, Authentication authentication) {
        Usuari actual = obtenirUsuariDeToken(authentication);
        serveiUsuari.canviarNomUsuari(actual, payload.get("nouNom"));
        return ResponseEntity.ok("Nom actualitzat correctament");
    }

    @PutMapping("/me/correu")
    public ResponseEntity<?> canviarCorreu(@RequestBody Map<String, String> payload, Authentication authentication) {
        Usuari actual = obtenirUsuariDeToken(authentication);
        serveiUsuari.solicitarCanviCorreu(actual, payload.get("nouCorreu"));
        return ResponseEntity.ok("S'ha enviat un token de verificació al nou correu");
    }

    @PutMapping("/me/contrassenya")
    public ResponseEntity<?> canviarContrassenya(@RequestBody Map<String, String> payload, Authentication authentication) {
        Usuari actual = obtenirUsuariDeToken(authentication);
        serveiUsuari.canviarContrassenya(actual, payload.get("actual"), payload.get("nova"), payload.get("confirmacio"));
        return ResponseEntity.ok("La contrassenya s'ha canviat correctament");
    }

    @GetMapping("/tots")
    public ResponseEntity<?> obtenirTotsElsUsuaris(Authentication authentication) {
        try {
            System.out.println("==================================================");
            System.out.println("DEBUG OBTENIR TOTS ELS USUARIS (WEB)");

            if (authentication == null || !authentication.isAuthenticated()) {
                return ResponseEntity.status(401).body("No autenticat");
            }

            Usuari actual = obtenirUsuariDeToken(authentication);
            System.out.println("Usuari fent la petició: " + actual.getNomUsuari());
            System.out.println("És admin segons la BBDD? " + actual.esAdmin());
            System.out.println("==================================================");

            if (!actual.esAdmin()) {
                return ResponseEntity.status(403).body("No pots accedir a la gestió d'usuaris ja que no ets administrador");
            }

            // ✅ CANVI CLAU: No cridem al ServeiUsuari (que depèn de la sessió d'escriptori).
            // Cridem directament al Repositori, que és segur, ràpid i funciona a la web.
            return ResponseEntity.ok(usuariRepository.findAll());

        } catch (Exception e) {
            System.err.println("❌ ERROR CRÍTIC A obtenirTotsElsUsuaris: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error intern del servidor: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/rol")
    public ResponseEntity<?> canviarRol(@PathVariable int id, @RequestBody Map<String, String> payload) {
        Usuari usuari = serveiUsuari.obtenirPerId(id);

        if ("ADMINISTRADOR".equalsIgnoreCase(payload.get("rol"))) {
            serveiUsuari.ferAdmin(usuari);
        } else {
            serveiUsuari.ferUsuari(usuari);
        }

        return ResponseEntity.ok("Rol actualitzat");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarUsuari(@PathVariable int id) {
        Usuari usuari = serveiUsuari.obtenirPerId(id);
        serveiUsuari.eliminar(usuari);
        return ResponseEntity.ok("Usuari eliminat");
    }
}
