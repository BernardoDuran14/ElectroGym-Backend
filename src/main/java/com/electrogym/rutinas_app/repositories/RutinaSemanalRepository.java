package com.electrogym.rutinas_app.repositories;

import com.electrogym.rutinas_app.entities.RutinaSemanal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RutinaSemanalRepository extends JpaRepository<RutinaSemanal, Integer> {
    // Esto permitirá que RutinaService guarde los días de entrenamiento
}