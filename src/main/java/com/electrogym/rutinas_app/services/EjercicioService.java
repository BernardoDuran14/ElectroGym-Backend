package com.electrogym.rutinas_app.services;

import com.electrogym.rutinas_app.entities.Ejercicio;
import com.electrogym.rutinas_app.repositories.EjercicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EjercicioService {

    @Autowired
    private EjercicioRepository ejercicioRepository;

    public List<Ejercicio> listarEjercicios() {
        return ejercicioRepository.findAll();
    }

    public Ejercicio guardarEjercicio(Ejercicio ejercicio) {
        return ejercicioRepository.save(ejercicio);
    }
}