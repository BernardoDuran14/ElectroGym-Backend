package com.electrogym.rutinas_app.services;

import com.electrogym.rutinas_app.entities.Usuario;
import com.electrogym.rutinas_app.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service // Le dice a Spring que esta clase contiene la lógica de negocio
public class UsuarioService {

    @Autowired // Conecta automáticamente con el repositorio que ya creaste
    private UsuarioRepository usuarioRepository;

    public Usuario registrar(Usuario usuario) {
        // Lógica: Antes de guardar, le asignamos la fecha de hoy
        usuario.setFechaRegistro(LocalDate.now());
        usuario.setEstado(true);
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> obtenerTodos() {
        return usuarioRepository.findAll();
    }
}