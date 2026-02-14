package com.electrogym.rutinas_app.repositories;

import com.electrogym.rutinas_app.entities.Ejercicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EjercicioRepository extends JpaRepository<Ejercicio, Integer> { }