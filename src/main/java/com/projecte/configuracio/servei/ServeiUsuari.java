package com.projecte.configuracio.servei;

import com.projecte.classes.Usuari;
import com.projecte.classes.enums.usu.Rol;
import com.projecte.configuracio.servei.excepcions.mixt.NoSeleccionatException;
import com.projecte.configuracio.servei.excepcions.usu.*;
import com.projecte.configuracio.servei.excepcions.mixt.ValidacioException;
import com.projecte.gui.util.Validacions;
import com.projecte.configuracio.repositoris.UsuariRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class ServeiUsuari {
    private final UsuariRepository usuariRepository;
    private final ServeiSessioUsuari serveiSessioUsuari;
    private final CorreuServei correuServei;

    public ServeiUsuari(UsuariRepository usuariRepository, ServeiSessioUsuari serveiSessioUsuari, CorreuServei correuServei) {
        this.usuariRepository = usuariRepository;
        this.serveiSessioUsuari = serveiSessioUsuari;
        this.correuServei = correuServei;
    }

    @Transactional
    public String registrar(Usuari usuari, String confirmacio) {

        validarRegistre(usuari, confirmacio);
        comprovarExistenciaNomUsuari(usuari);
        comprovarExistenciaCorreu(usuari);

        String token = generarToken();

        configurarNouUsuari(usuari, token);

        usuariRepository.save(usuari);

        correuServei.enviarToken(usuari.getCorreuElectronic(), token);

        return token;
    }

    @Transactional
    public void verificarToken(String token) {
        Usuari usuari = obtenirUsuariPerToken(token);

        activarCompte(usuari);
    }

    public Usuari iniciSessio(String correu, String contrassenya) {
        Usuari usuari = obtenirUsuariPerCorreu(correu);

        validarUsuariVerificat(usuari);
        validarCredencials(usuari, contrassenya);

        return usuari;
    }

    @Transactional
    public void solicitarRecuperacio(String correu) {
        Usuari usuari = obtenirUsuariPerCorreu(correu);

        String token = generarToken();

        usuari.setTokenRecuperacio(token);
        usuari.setExpiracioTokenRecuperacio(LocalDateTime.now().plusMinutes(15));

        usuariRepository.save(usuari);

        correuServei.enviarTokenRecuperacio(correu, token);
    }

    @Transactional
    public void canviarNomUsuari(Usuari usuari, String nouNom) {
        nouNom = nouNom.trim();

        if (nouNom.isBlank()) {
            throw new ValidacioException("Has d'introduir un nom d'usuari");
        }

        if (nouNom.length() < 2) {
            throw new ValidacioException("El nom d'usuari ha de tenir un mínim de 2 caràcters");
        }

        if (nouNom.length() > 40) {
            throw new ValidacioException("El nom d'usuari no pot contenir més de 40 caràcters");
        }

        if (!Validacions.nomUsuariValid(nouNom)) {
            throw new ValidacioException("El format del nom és invàlid");
        }

        if (nouNom.equalsIgnoreCase(usuari.getNomUsuari())) {
            throw new ValidacioException("El nom d'usuari no pot ser igual al que ja tenies");
        }

        if (usuariRepository.existsByNomUsuari(nouNom)) {
            throw new JaEnUsException("El nom d'usuari ja està en ús");
        }

        usuari.setNomUsuari(nouNom);
        usuariRepository.save(usuari);
    }

    public void solicitarCanviCorreu(Usuari usuari, String nouCorreu) {
        nouCorreu = nouCorreu.trim();

        if (nouCorreu.isBlank()) {
            throw new CorreuInvalidException("Has d'introduir un correu electrònic");
        }

        if (nouCorreu.equalsIgnoreCase(usuari.getCorreuElectronic())) {
            throw new CorreuInvalidException("El correu nou és igual que el que ja tenies");
        }

        if (usuariRepository.existsByCorreuElectronic(nouCorreu)) {
            throw new CorreuInvalidException("Aquest correu electrònic ja està registrat");
        }

        String token = generarToken();

        usuari.setCorreuPendent(nouCorreu);
        usuari.setTokenCanviCorreu(token);
        usuari.setExpiracioTokenCanviCorreu(LocalDateTime.now().plusMinutes(15));

        usuariRepository.save(usuari);

        correuServei.enviarTokenCanviCorreu(nouCorreu, token);
    }

    @Transactional
    public void verificarCanviCorreu(String token) {
        Usuari usuari = usuariRepository.findByTokenCanviCorreu(token).orElseThrow(() ->
                new TokenInvalidException("El token no és vàlid"));

        if (usuari.getExpiracioTokenCanviCorreu() == null || usuari.getExpiracioTokenCanviCorreu().isBefore(LocalDateTime.now())) {
            throw new TokenInvalidException("El token ha caducat");
        }

        if (usuari.getCorreuPendent() == null || usuari.getCorreuPendent().isBlank()) {
            throw new TokenInvalidException("No hi ha cap canvi de correu pendent");
        }

        usuari.setCorreuElectronic(usuari.getCorreuPendent());

        usuari.setCorreuPendent(null);
        usuari.setTokenCanviCorreu(null);
        usuari.setExpiracioTokenCanviCorreu(null);

        usuariRepository.save(usuari);
    }

    @Transactional
    public void canviarContrassenya(Usuari usuari, String contrassenyaActual, String novaContrassenya, String confirmacio) {
        validarUsuariNoNul(usuari);

        if (!ContrassenyaServei.verificar(contrassenyaActual, usuari.getContrassenya())) {
            throw new ValidacioException("La contrassenya actual és incorrecta");
        }

        validarNovaContrassenya(novaContrassenya);

        if (!novaContrassenya.equals(confirmacio)) {
            throw new ValidacioException("Les contrassenyes no coincideixen");
        }

        usuari.setContrassenya(ContrassenyaServei.hash(novaContrassenya));

        usuariRepository.save(usuari);
    }

    public Usuari verificarTokenRecuperacio(String token) {
        Usuari usuari = usuariRepository.findByTokenRecuperacio(token)
                .orElseThrow(() -> new ValidacioException("El token de recuperació no és vàlid"));

        validarCaducitatToken(usuari);

        return usuari;
    }

    private void validarCaducitatToken(Usuari usuari) {
        if (usuari.getExpiracioTokenRecuperacio() == null) {
            throw new ValidacioException("El token de recuperació no és vàlid");
        }

        if (usuari.getExpiracioTokenRecuperacio().isBefore(LocalDateTime.now())) {
            throw new ValidacioException("El token de recuperació ha caducat");
        }
    }

    public void restablirContrassenya(Usuari usuari, String novaContrassenya) {
        validarNovaContrassenya(novaContrassenya);

        usuari.setContrassenya(ContrassenyaServei.hash(novaContrassenya));

        usuari.setTokenRecuperacio(null);
        usuari.setExpiracioTokenRecuperacio(null);

        usuariRepository.save(usuari);
    }

    public List<Usuari> obtenirTots() {
        validarAdministrador();
        return usuariRepository.findAll();
    }

    public void ferAdmin(Usuari usuari) {
        validarAdministrador();
        canviarRol(usuari, Rol.ADMINISTRADOR);
    }

    public void ferUsuari(Usuari usuari) {
        validarAdministrador();
        canviarRol(usuari, Rol.USUARI);
    }

    @Transactional
    public void canviarRol(Usuari usuari, Rol rol) {
        validarUsuariNoNul(usuari);
        validarAdministrador();

        if (usuari.getRol() == rol) {
            return;
        }

        actualitzarRol(usuari, rol);
    }

    private String generarToken() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    private void actualitzarRol(Usuari usuari, Rol rol) {
        usuari.setRol(rol);
        usuariRepository.save(usuari);
    }

    private void activarCompte(Usuari usuari) {
        usuari.setValidat(true);
        usuari.setTokenValidacio(null);

        usuariRepository.save(usuari);
    }

    @Transactional
    public void eliminar(Usuari usuari) {
        validarAdministrador();
        validarEliminacio(usuari);

        usuariRepository.delete(usuari);
    }

    public boolean esUltimAdministrador(Usuari usuari) {
        List<Usuari> usuaris = usuariRepository.findAll();

        long admins = usuaris.stream()
                .filter(u -> u.getRol() == Rol.ADMINISTRADOR)
                .count();

        return admins <= 1;
    }

    private Usuari obtenirUsuariPerCorreu(String correu) {
        return usuariRepository.findByCorreuElectronic(correu).orElseThrow(() -> new ValidacioException("Aquest usuari no existeix al sistema"));
    }

    private Usuari obtenirUsuariPerToken(String token) {
        Usuari usuari = usuariRepository.findByTokenValidacio(token).orElseThrow(() -> new ValidacioException("Aquest usuari no existeix"));

        if (usuari.isValidat()) {
            throw new ValidacioException("Aquest compte ja està verificat");
        }

        return usuari;
    }

    private void validarUsuariVerificat(Usuari usuari) {
        if (!usuari.isValidat()) {
            throw new ValidacioException("Aquest compte no està verificat");
        }
    }

    private void validarCredencials(Usuari usuari, String contrassenya) {
        if (!ContrassenyaServei.verificar(contrassenya, usuari.getContrassenya())) {
            throw new ValidacioException("La contrassenya és incorrecta");
        }
    }

    private void validarRegistre(Usuari usuari, String confirmacio) {
        validarNom(usuari);
        validarCorreu(usuari);
        validarContrassenya(usuari);
        validarConfirmacio(usuari, confirmacio);
    }

    private void validarNom(Usuari usuari) {
        String nom = usuari.getNomUsuari();

        if (nom == null || nom.isBlank()) {
            throw new ValidacioException("Has d'introduir un nom d'usuari");
        }

        if (nom.length() < 2) {
            throw new ValidacioException("El nom no pot tenir menys de 2 caràcters");
        }

        if (nom.length() > 40) {
            throw new ValidacioException("El nom d'usuari no pot contenir més de 40 caràcters");
        }

        if (!Validacions.nomUsuariValid(nom)) {
            throw new ValidacioException("El format del nom d'usuari és invàlid");
        }
    }

    private void validarCorreu(Usuari usuari) {
        String correu = usuari.getCorreuElectronic();

        if (correu == null || correu.isBlank()) {
            throw new ValidacioException("Has d'introduir un correu electrònic");
        }

        if (!Validacions.correuValid(correu)) {
            throw new ValidacioException("El format del correu és incorrecte");
        }
    }

    private void validarNovaContrassenya(String novaContrassenya) {
        if (novaContrassenya == null || novaContrassenya.isBlank()) {
            throw new ValidacioException("Has d'introduir una contrassenya");
        }

        if (novaContrassenya.length() < 8) {
            throw new ValidacioException("La contrassenya ha de contenir 8 caràcters o més");
        }

        if (novaContrassenya.length() > 100) {
            throw new ValidacioException("La contrassenya ha de contenir 100 caràcters o menys");
        }
    }

    private void validarContrassenya(Usuari usuari) {
        validarNovaContrassenya(usuari.getContrassenya());
    }

    private void validarConfirmacio(Usuari usuari, String confirmacio) {
        if (confirmacio == null || confirmacio.isBlank()) {
            throw new ValidacioException("Has de confirmar la teva contrassenya");
        }

        if (!usuari.getContrassenya().equals(confirmacio)) {
            throw new ValidacioException("Les contrassenyes no coincideixen");
        }
    }

    private void validarEliminacio(Usuari usuari) {
        validarUsuariNoNul(usuari);
        validarNoEsUsuariActual(usuari);
        validarUltimAdministrador(usuari);
    }

    private void validarNoEsUsuariActual(Usuari usuari) {
        Usuari actual = serveiSessioUsuari.obtenirUsuariActual();

        if (actual != null && Objects.equals(actual.getId(), usuari.getId())) {
            throw new EliminacioUsuariPropiException("No pots eliminar el teu propi usuari");
        }
    }

    private void validarUltimAdministrador(Usuari usuari) {
        if (usuari.getRol() == Rol.ADMINISTRADOR && esUltimAdministrador(usuari)) {
            throw new UltimAdministradorException("No pots eliminar l'últim administrador del sistema");
        }
    }

    private void comprovarExistenciaNomUsuari(Usuari usuari) {
        if (usuariRepository.existsByNomUsuari(usuari.getNomUsuari())) {
            throw new JaEnUsException("Aquest nom d'usuari ja està en ús");
        }
    }

    private void comprovarExistenciaCorreu(Usuari usuari) {
        if (usuariRepository.existsByCorreuElectronic(usuari.getCorreuElectronic())) {
            throw new JaEnUsException("Aquest correu electrònic ja està en ús");
        }
    }

    private void configurarNouUsuari(Usuari usuari, String token) {
        usuari.setContrassenya(ContrassenyaServei.hash(usuari.getContrassenya()));
        usuari.setRol(Rol.USUARI);
        usuari.setValidat(false);
        usuari.setTokenValidacio(token);
    }

    private void validarUsuariNoNul(Usuari usuari) {
        if (usuari == null) {
            throw new NoSeleccionatException("Has de seleccionar un usuari");
        }
    }

    private void validarAdministrador() {
        Usuari actual = serveiSessioUsuari.obtenirUsuariActual();

        if (actual == null || actual.getRol() != Rol.ADMINISTRADOR) {
            throw new ValidacioException("Només els administradors poden gestionar els usuaris");
        }
    }

    public Usuari obtenirPerId(int id) {
        return usuariRepository.findById(id).orElseThrow(() -> new UsuariNulException("No s'ha trobat l'usuari"));
    }
}
