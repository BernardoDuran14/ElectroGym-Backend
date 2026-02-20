package com.electrogym.rutinas_app.repositories;

import com.electrogym.rutinas_app.entities.DetalleSesionEjercicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DetalleSesionEjercicioRepository extends JpaRepository<DetalleSesionEjercicio, Integer> {

    // Esta consulta busca el último registro de un ejercicio específico para un usuario
    // sirve para la lógica de "Sugerir peso basado en el histórico"
    Optional<DetalleSesionEjercicio> findFirstBySesionUsuarioIdAndEjercicioIdOrderBySesionFechaFinDesc(Integer usuarioId, Integer ejercicioId);
}