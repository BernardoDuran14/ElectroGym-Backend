package com.electrogym.rutinas_app.controllers;

import com.electrogym.rutinas_app.entities.Usuario;
import com.electrogym.rutinas_app.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Indica que esto es una API (devuelve datos, no páginas HTML completas)
@RequestMapping("/api/usuarios") // La dirección base para este controlador
@CrossOrigin(origins = "*") // Permite que el Frontend se conecte sin bloqueos de seguridad básicos
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping // Cuando el navegador pida: GET /api/usuarios
    public List<Usuario> listar() {
        return usuarioService.obtenerTodos();
    }

    @PostMapping // Cuando envíes datos para registrar: POST /api/usuarios
    public Usuario guardar(@RequestBody Usuario usuario) {
        return usuarioService.registrar(usuario);
    }

    @PostMapping("/registrar")
    public Usuario registrar(@RequestBody Usuario usuario) {
        return usuarioService.registrar(usuario);
    }
}