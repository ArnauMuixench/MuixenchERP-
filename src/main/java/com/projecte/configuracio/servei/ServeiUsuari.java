package com.projecte.configuracio.servei;

import com.projecte.classes.Usuari;
import com.projecte.classes.enums.usu.Rol;
import com.projecte.configuracio.servei.excepcions.mixt.NoSeleccionatException;
import com.projecte.configuracio.servei.excepcions.usu.EliminacioUsuariPropiException;
import com.projecte.configuracio.servei.excepcions.usu.JaEnUsException;
import com.projecte.configuracio.servei.excepcions.usu.UltimAdministradorException;
import com.projecte.configuracio.servei.excepcions.mixt.ValidacioException;
import com.projecte.gui.util.Validacions;
import com.projecte.configuracio.repositoris.UsuariRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServeiUsuari {
    private final UsuariRepository usuariRepository;
    private final ServeiSessioUsuari serveiSessioUsuari;

    public ServeiUsuari(UsuariRepository usuariRepository, ServeiSessioUsuari serveiSessioUsuari) {
        this.usuariRepository = usuariRepository;
        this.serveiSessioUsuari = serveiSessioUsuari;
    }

    @Transactional
    public String registrar(Usuari usuari, String confirmacio) {

        validarRegistre(usuari, confirmacio);
        comprovarExistenciaNomUsuari(usuari);
        comprovarExistenciaCorreu(usuari);

        String token = UUID.randomUUID().toString();

        configurarNouUsuari(usuari, token);

        usuariRepository.save(usuari);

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

    private void validarContrassenya(Usuari usuari) {
        String contrassenya = usuari.getContrassenya();

        if (contrassenya == null || contrassenya.isBlank()) {
            throw new ValidacioException("Has d'introduir una contrassenya");
        }

        if (contrassenya.length() < 8) {
            throw new ValidacioException("La contrassenya ha de contenir almenys 8 caràcters");
        }

        if (contrassenya.length() > 100) {
            throw new ValidacioException("La contrassenya ha de contenir 100 caràcters o menys");
        }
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

        if (actual != null && actual.getId() == usuari.getId()) {
            throw new EliminacioUsuariPropiException("No pots eliminar el teu propi usuari");
        }
    }

    private void validarUltimAdministrador(Usuari usuari) {
        if (esUltimAdministrador(usuari)) {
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
}
