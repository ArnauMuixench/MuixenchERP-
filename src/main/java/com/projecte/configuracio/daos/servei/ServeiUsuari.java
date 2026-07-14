package com.projecte.configuracio.daos.servei;

import com.projecte.classes.Usuari;
import com.projecte.classes.enums.usu.Rol;
import com.projecte.configuracio.daos.UsuariDAO;
import com.projecte.configuracio.daos.servei.excepcions.mixt.NoSeleccionatException;
import com.projecte.configuracio.daos.servei.excepcions.usu.EliminacioUsuariPropiException;
import com.projecte.configuracio.daos.servei.excepcions.usu.JaEnUsException;
import com.projecte.configuracio.daos.servei.excepcions.usu.UltimAdministradorException;
import com.projecte.configuracio.daos.servei.excepcions.usu.ValidacioException;
import com.projecte.configuracio.hivernacle.FactoriaSessions;
import com.projecte.gui.util.Validacions;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServeiUsuari {
    private final UsuariDAO dao = new UsuariDAO();

    public String registrar(Usuari usuari, String confirmacio) {

        validarRegistre(usuari, confirmacio);

        try (Session sessio = novaSessio()){
            Transaction tx = sessio.beginTransaction();

            try {
                comprovarExistenciaNomUsuari(usuari, sessio);
                comprovarExistenciaCorreu(usuari, sessio);

                String token = UUID.randomUUID().toString();

                inicialitzarNouUsuari(usuari, token);

                dao.desar(usuari, sessio);

                tx.commit();

                return token;
            } catch (Exception ex) {
                tx.rollback();
                throw  ex;
            }
        }
    }

    public void verificarToken(String token) {
        try (Session sessio = novaSessio()){
            Transaction tx = sessio.beginTransaction();

            try {
                Usuari usuari = obtenirUsuariPerToken(token, sessio);

                activarCompte(usuari, sessio);

                tx.commit();

            } catch (Exception ex) {
                tx.rollback();
                throw ex;
            }
        }
    }

    public Usuari iniciSessio(String correu, String contrassenya) {
        try (Session sessio = novaSessio()){
            Usuari usuari = obtenirUsuariPerCorreu(correu, sessio);

            validarUsuariVerificat(usuari);
            validarCredencials(usuari, contrassenya);

            return usuari;
        }
    }

    public List<Usuari> obtenirTots() {
        try (Session sessio = novaSessio()){
            return dao.obtenirTots(sessio);
        }
    }

    public void ferAdmin(Usuari usuari) {
        canviarRol(usuari, Rol.ADMINISTRADOR);
    }

    public void ferUsuari(Usuari usuari) {
        canviarRol(usuari, Rol.USUARI);
    }

    public void canviarRol(Usuari usuari, Rol rol) {
        if (usuari == null) {
            throw new NoSeleccionatException("Has de seleccionar un usuari");
        }

        if (usuari.getRol() == rol) {
            return;
        }

        try (Session sessio = novaSessio()){
            Transaction tx = sessio.beginTransaction();

            try {
                actualitzarRol(usuari, rol, sessio);

                tx.commit();
            } catch (Exception ex) {
                tx.rollback();
                throw ex;
            }
        }
    }

    private void activarCompte(Usuari usuari, Session sessio) {
        usuari.setValidat(true);
        usuari.setTokenValidacio(null);

        dao.actualitzar(usuari, sessio);
    }

    public void eliminar(Usuari usuari) {
        validarEliminacio(usuari);

        try (Session sessio = novaSessio()){
            Transaction tx = sessio.beginTransaction();

            try {
                dao.eliminar(usuari, sessio);
                tx.commit();
            } catch (Exception ex) {
                tx.rollback();
                throw ex;
            }
        }
    }

    public boolean esUltimAdministrador(Usuari usuari) {
        if (usuari == null || usuari.getRol() != Rol.ADMINISTRADOR) {
            return false;
        }

        try (Session sessio = novaSessio()) {
            List<Usuari> usuaris = dao.obtenirTots(sessio);

            long admins = usuaris.stream().filter(usuari1 -> usuari1.getRol() == Rol.ADMINISTRADOR).count();

            return admins <= 1;
        }
    }

    private Usuari obtenirUsuariPerCorreu(String correu, Session sessio) {
        Usuari usuari = dao.cercaPerMail(correu, sessio);

        if (usuari == null) {
            throw new ValidacioException("Aquest usuari no existeix al sistema");
        }

        return usuari;
    }

    private Usuari obtenirUsuariPerToken(String token, Session sessio) {
        Usuari usuari = dao.cercaPerToken(token, sessio);

        if (usuari == null) {
            throw new ValidacioException("El token no és vàlid");
        }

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
        validarContrassenya(usuari, confirmacio);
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

        if (!Validacions.nomUsuariInvalid(nom)) {
            throw new ValidacioException("El format del nom d'usuari és invàlid");
        }
    }

    private void validarCorreu(Usuari usuari) {
        String correu = usuari.getCorreuElectronic();

        if (correu == null || correu.isBlank()) {
            throw new ValidacioException("Has d'introduir un correu electrònic");
        }

        if (!Validacions.correuInvalid(correu)) {
            throw new ValidacioException("El format del correu és incorrecte");
        }
    }

    private void validarContrassenya(Usuari usuari, String confirmacio) {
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

        if (confirmacio == null || confirmacio.isBlank()) {
            throw new ValidacioException("Has de confirmar la teva contrassenya");
        }

        if (!usuari.getContrassenya().equals(confirmacio)) {
            throw new ValidacioException("Les contrassenyes no coincideixen");
        }
    }

    private void validarEliminacio(Usuari usuari) {
        if (usuari == null) {
            throw new NoSeleccionatException("Has de seleccionar un usuari");
        }

        Usuari actual = ServeiSessioUsuari.obtenirUsuariActual();

        if (actual != null && actual.getId() == usuari.getId()) {
            throw new EliminacioUsuariPropiException("No pots eliminar el teu propi compte");
        }

        if (esUltimAdministrador(usuari)) {
            throw new UltimAdministradorException("No pots eliminar l'últim administrador del sistema");
        }
    }

    private void comprovarExistenciaNomUsuari(Usuari usuari, Session sessio) {
        if (dao.cercaPerNom(usuari.getNomUsuari(), sessio) != null) {
            throw new JaEnUsException("Aquest nom d'usuari ja està en ús");
        }
    }

    private void comprovarExistenciaCorreu(Usuari usuari, Session sessio) {
        if (dao.cercaPerMail(usuari.getCorreuElectronic(), sessio) != null) {
            throw new JaEnUsException("Aquest correu electrònic ja està en ús");
        }
    }

    private void inicialitzarNouUsuari(Usuari usuari, String token) {
        usuari.setContrassenya(ContrassenyaServei.hash(usuari.getContrassenya()));
        usuari.setRol(Rol.USUARI);
        usuari.setValidat(false);
        usuari.setTokenValidacio(token);
    }

    private void actualitzarRol(Usuari usuari, Rol rol, Session sessio) {
        usuari.setRol(rol);

        dao.actualitzar(usuari, sessio);
    }

    private Session novaSessio() {
        return FactoriaSessions.getFactoria().openSession();
    }
}
