package com.projecte.classes;

import com.projecte.classes.enums.usu.Rol;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

//Classe entitat que simbolitza cada usuari registrat al sistema

@NoArgsConstructor
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

@Entity
@Table(name = "usuaris")
public class Usuari {
    //Identificador
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    @ToString.Include
    private int id;

    //Informació personal de l'usuari
    @Column(name = "nom_complet_usuari", nullable = false, unique = true)
    @ToString.Include
    private String nomUsuari;

    @Column(name = "correu_electronic", nullable = false, unique = true)
    @ToString.Include
    private String correuElectronic;

    //Seguretat
    @Column(name = "contrassenya_acces", nullable = false)
    private String contrassenya;

    @Column(name = "token_validacio", length = 255)
    private String tokenValidacio;

    private String tokenRecuperacio;
    private LocalDateTime expiracioTokenRecuperacio;

    @Column(name = "validat", nullable = false)
    private boolean validat;

    //Rol que ocupa dins del sistema
    @Enumerated(EnumType.STRING)
    @Column(name = "rol")
    @ToString.Include
    private Rol rol;

    private String correuPendent;
    private String tokenCanviCorreu;
    private LocalDateTime expiracioTokenCanviCorreu;

    public Usuari(String nomUsuari, String correuElectronic, String contrassenya, Rol rol, String tokenValidacio) {
        this.nomUsuari = nomUsuari;
        this.correuElectronic = correuElectronic;
        this.contrassenya = contrassenya;
        this.rol = rol;
        this.tokenValidacio = tokenValidacio;
    }
}
