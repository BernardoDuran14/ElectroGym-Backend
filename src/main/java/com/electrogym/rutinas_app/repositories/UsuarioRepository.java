package com.electrogym.rutinas_app.repositories;

import com.electrogym.rutinas_app.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // Aquí ya tienes métodos como: .save(), .findAll(), .deleteById()
    // Solo agregamos este para buscar por email cuando el usuario inicie sesión:
    Usuario findByEmail(String email);
}