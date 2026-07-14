package com.projecte.classes;

import com.projecte.classes.enums.usu.Rol;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name = "usuaris")
public class Usuari {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nom_complet_usuari")
    private String nomUsuari;

    @Column(name = "correu_electronic")
    private String correuElectronic;

    @Column(name = "contrassenya_acces")
    private String contrassenya;

    @Enumerated(EnumType.STRING)
    @Column(name = "rol")
    private Rol rol;

    @Column(name = "token_validacio")
    private String tokenValidacio;

    @Column(name = "validat")
    private boolean validat;

    public Usuari(String nomUsuari, String correuElectronic, String contrassenya, Rol rol, String tokenValidacio) {
        this.nomUsuari = nomUsuari;
        this.correuElectronic = correuElectronic;
        this.contrassenya = contrassenya;
        this.rol = rol;
        this.tokenValidacio = tokenValidacio;
    }
}
