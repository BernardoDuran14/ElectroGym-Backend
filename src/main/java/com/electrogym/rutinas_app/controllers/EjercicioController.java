package com.electrogym.rutinas_app.controllers;

import com.electrogym.rutinas_app.entities.Ejercicio;
import com.electrogym.rutinas_app.services.EjercicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ejercicios")
@CrossOrigin(origins = "*")
public class EjercicioController {

    @Autowired
    private EjercicioService ejercicioService;

    @GetMapping
    public List<Ejercicio> listar() {
        return ejercicioService.listarEjercicios();
    }

    @PostMapping
    public Ejercicio agregar(@RequestBody Ejercicio ejercicio) {
        return ejercicioService.guardarEjercicio(ejercicio);
    }
}