package sn.isi.diti.achatenlignems.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import sn.isi.diti.achatenlignems.service.JwtService;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        //  1. Ignorer les routes publiques
        if (path.startsWith("/auth/")
                || path.startsWith("/swagger-ui")
                || path.startsWith("/api-docs")
                || path.startsWith("/v3/api-docs")
                || path.startsWith("/webjars")) {

            filterChain.doFilter(request, response);
            return;
        }

        //  Récupérer le header Authorization
        String authHeader = request.getHeader("Authorization");

        // Si pas de token → laisser passer (Spring gérera après)
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            //  Extraire le token
            String token = authHeader.substring(7);

            // Vérifier le token
            if (!jwtService.validateToken(token)) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Token invalide ou expiré");
                return;
            }

            //  Extraire l'utilisateur (email)
            String email = jwtService.extractEmail(token);

            // Créer l'authentification
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(
                            email,
                            null,
                            List.of() // roles (tu peux ajouter plus tard)
                    );

            // Injecter dans le contexte Spring Security
            SecurityContextHolder.getContext().setAuthentication(authentication);

        } catch (Exception e) {
            // Sécurité : éviter crash + message clair
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Erreur lors du traitement du token");
            return;
        }

        // Continuer la chaîne
        filterChain.doFilter(request, response);
    }
}