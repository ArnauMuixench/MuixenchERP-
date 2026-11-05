package com.projecte.api.seguretat;

import com.projecte.configuracio.repositoris.UsuariRepository;
import com.projecte.classes.Usuari;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ServeiPersonalitzatDetallsUsuari implements UserDetailsService {
    private final UsuariRepository usuariRepository;

    public ServeiPersonalitzatDetallsUsuari(UsuariRepository usuariRepository) {
        this.usuariRepository = usuariRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String nomUsuari) throws UsernameNotFoundException {
        Usuari usuari = usuariRepository.findByNomUsuari(nomUsuari).orElseThrow(() -> new UsernameNotFoundException("L'usuari no s'ha trobat"));

        return User.builder()
                .username(usuari.getNomUsuari())
                .password(usuari.getContrassenya())
                .roles(String.valueOf(usuari.getRol()))
                .build();
    }
}
