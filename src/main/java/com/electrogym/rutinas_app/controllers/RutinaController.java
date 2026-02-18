package com.electrogym.rutinas_app.controllers;

import com.electrogym.rutinas_app.entities.Rutina;
import com.electrogym.rutinas_app.entities.Usuario;
import com.electrogym.rutinas_app.services.RutinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rutinas")
@CrossOrigin(origins = "*") // Permite conexión con el Frontend (Angular/React)
public class RutinaController {

    @Autowired
    private RutinaService rutinaService;

    /**
     * Endpoint para generar una rutina personalizada.
     * Ejemplo de uso: POST /api/rutinas/generar?objetivo=Fuerza&nivel=Principiante
     * El cuerpo (Body) debe contener el JSON del usuario.
     */
    @PostMapping("/generar")
    public ResponseEntity<Rutina> generarRutina(
            @RequestBody Usuario usuario,
            @RequestParam String objetivo,
            @RequestParam String nivel) {

        try {
            Rutina rutinaCreada = rutinaService.generarRutinaCompleta(usuario, objetivo, nivel);
            return ResponseEntity.ok(rutinaCreada);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}