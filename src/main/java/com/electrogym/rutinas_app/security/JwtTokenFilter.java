package com.electrogym.rutinas_app.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class JwtTokenFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    // Lista de rutas públicas que NO necesitan token
    private final List<String> rutasPublicas = Arrays.asList(
            "/api/auth/login",
            "/api/usuarios/registrar"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Verificar si la ruta actual es pública
        String path = request.getRequestURI();
        if (esRutaPublica(path)) {
            filterChain.doFilter(request, response); // Saltar el filtro
            return;
        }

        try {
            // 1. Obtener el token del header "Authorization"
            String header = request.getHeader("Authorization");
            String token = null;

            if (header != null && header.startsWith("Bearer ")) {
                token = header.substring(7);
            }

            // 2. Si el token es válido, autorizar la petición
            if (token != null && jwtUtils.validarToken(token)) {
                String email = jwtUtils.getEmailFromToken(token);

                // Creamos la autenticación para Spring
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(email, null, new ArrayList<>());

                // Guardamos la autenticación en el contexto de seguridad
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        } catch (Exception e) {
            // Si algo falla, el contexto queda vacío y dará 403
            logger.error("No se pudo configurar la autenticación del usuario");
        }

        filterChain.doFilter(request, response);
    }

    private boolean esRutaPublica(String path) {
        for (String ruta : rutasPublicas) {
            if (path.contains(ruta)) {
                return true;
            }
        }
        return false;
    }
}