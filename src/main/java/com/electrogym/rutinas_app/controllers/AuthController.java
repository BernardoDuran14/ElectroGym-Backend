package com.electrogym.rutinas_app.controllers;

import com.electrogym.rutinas_app.entities.Usuario;
import com.electrogym.rutinas_app.security.JwtUtils;
import com.electrogym.rutinas_app.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");

        Usuario usuario = usuarioService.buscarPorEmail(email);

        if (usuario != null && passwordEncoder.matches(password, usuario.getPassword())) {
            // Si los datos son correctos, generamos el token
            String token = jwtUtils.generarToken(email);

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("usuario", usuario);

            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(401).body("Credenciales incorrectas");
        }
    }
}