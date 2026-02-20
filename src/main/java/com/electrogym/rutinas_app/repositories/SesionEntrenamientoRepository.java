package com.electrogym.rutinas_app.repositories;

import com.electrogym.rutinas_app.entities.SesionEntrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SesionEntrenamientoRepository extends JpaRepository<SesionEntrenamiento, Integer> {
    // Busca todas las sesiones de un usuario específico para el historial
    List<SesionEntrenamiento> findByUsuarioIdOrderByFechaInicioDesc(Integer usuarioId);
}