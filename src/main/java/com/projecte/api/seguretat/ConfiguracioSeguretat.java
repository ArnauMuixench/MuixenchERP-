package com.projecte.api.seguretat;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class ConfiguracioSeguretat {
    private final UserDetailsService userDetailsService;
    private final FiltreJwt filtreJwt;

    public ConfiguracioSeguretat(UserDetailsService userDetailsService, FiltreJwt filtreJwt) {
        this.userDetailsService = userDetailsService;
        this.filtreJwt = filtreJwt;
    }

    @Bean
    public SecurityFilterChain cadenaFiltresSeguretat(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/public/**").permitAll()
                        .requestMatchers("/", "/index.html").permitAll()
                        .requestMatchers("/*.html").permitAll()
                        .requestMatchers("/css/**", "/js/**", "/img/**").permitAll()
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(proveidorAutenticacio())
                .addFilterBefore(filtreJwt, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationProvider proveidorAutenticacio() {
        DaoAuthenticationProvider autProveidor = new DaoAuthenticationProvider();
        autProveidor.setUserDetailsService(userDetailsService);
        autProveidor.setPasswordEncoder(codificacioContrassenya());

        return autProveidor;
    }

    @Bean
    public AuthenticationManager gestorAutenticacio(AuthenticationConfiguration configuracio) throws Exception {
        return configuracio.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder codificacioContrassenya() {
        return new BCryptPasswordEncoder();
    }
}
