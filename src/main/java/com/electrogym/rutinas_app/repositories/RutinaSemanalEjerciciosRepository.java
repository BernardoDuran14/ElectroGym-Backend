package com.electrogym.rutinas_app.repositories;

import com.electrogym.rutinas_app.entities.RutinaSemanalEjercicios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RutinaSemanalEjerciciosRepository extends JpaRepository<RutinaSemanalEjercicios, Integer> {
    List<RutinaSemanalEjercicios> findByRutinaSemanalId(Integer rutinaSemanalId);
}