package com.electrogym.rutinas_app.controllers;

import com.electrogym.rutinas_app.entities.*;
import com.electrogym.rutinas_app.services.ProgresoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/progreso")
@CrossOrigin(origins = "*")
public class ProgresoController {

    @Autowired
    private ProgresoService progresoService;

    // 1. Iniciar Sesión (POST /api/progreso/iniciar)
    @PostMapping("/iniciar")
    public ResponseEntity<SesionEntrenamiento> iniciar(@RequestBody Map<String, Integer> request) {
        // En el JSON de Postman envías: {"usuarioId": 1, "rutinaDiaId": 5}
        // Aquí simplificamos la lógica para la prueba
        Usuario user = new Usuario(); user.setId(request.get("usuarioId"));
        RutinaSemanal dia = new RutinaSemanal(); dia.setId(request.get("rutinaDiaId"));

        return ResponseEntity.ok(progresoService.iniciarSesion(user, dia));
    }

    // 2. Registrar Ejercicio (POST /api/progreso/registrar-ejercicio)
    @PostMapping("/registrar-ejercicio")
    public ResponseEntity<DetalleSesionEjercicio> registrar(@RequestBody Map<String, Object> request) {
        SesionEntrenamiento sesion = new SesionEntrenamiento();
        sesion.setId((Integer) request.get("sesionId"));

        Ejercicio ej = new Ejercicio();
        ej.setId((Integer) request.get("ejercicioId"));

        Double peso = Double.valueOf(request.get("peso").toString());
        Integer reps = (Integer) request.get("reps");

        return ResponseEntity.ok(progresoService.registrarEjercicio(sesion, ej, peso, reps));
    }

    // 3. Finalizar Sesión (POST /api/progreso/finalizar/{id})
    @PostMapping("/finalizar/{id}")
    public ResponseEntity<SesionEntrenamiento> finalizar(@PathVariable Integer id) {
        return ResponseEntity.ok(progresoService.finalizarSesion(id));
    }

    // 4. Sugerencia de peso (GET /api/progreso/sugerir/{usuarioId}/{ejercicioId})
    @GetMapping("/sugerir/{usuarioId}/{ejercicioId}")
    public ResponseEntity<Double> sugerir(@PathVariable Integer usuarioId, @PathVariable Integer ejercicioId) {
        return ResponseEntity.ok(progresoService.sugerirPeso(usuarioId, ejercicioId));
    }
}