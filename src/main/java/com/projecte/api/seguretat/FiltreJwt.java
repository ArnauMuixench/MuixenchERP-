package com.projecte.api.seguretat;

import com.projecte.configuracio.servei.ServeiJwt;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class FiltreJwt extends OncePerRequestFilter {

    private final ServeiJwt serveiJwt;
    private final UserDetailsService userDetailsService;

    public FiltreJwt(ServeiJwt serveiJwt, UserDetailsService userDetailsService) {
        this.serveiJwt = serveiJwt;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String capçaleraAuth = request.getHeader("Authorization");
        final String jwt;
        final String nomUsuari;

        if (capçaleraAuth == null || !capçaleraAuth.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        jwt = capçaleraAuth.substring(7);

        try {
            nomUsuari = serveiJwt.extreureNomUsuari(jwt);

            if (nomUsuari != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = this.userDetailsService.loadUserByUsername(nomUsuari);

                if (serveiJwt.isTokenValid(jwt, userDetails)) {
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities()
                    );
                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        } catch (Exception e) {
            logger.warn("Error processant token JWT: " + e.getMessage());
        }

        filterChain.doFilter(request, response);
    }
}
