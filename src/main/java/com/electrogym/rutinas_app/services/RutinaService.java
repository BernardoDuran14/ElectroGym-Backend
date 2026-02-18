package com.electrogym.rutinas_app.services;

import com.electrogym.rutinas_app.entities.*;
import com.electrogym.rutinas_app.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RutinaService {

    @Autowired
    private RutinaRepository rutinaRepository;

    @Autowired
    private RutinaSemanalRepository rutinaSemanalRepository;

    @Autowired
    private EjercicioRepository ejercicioRepository;

    @Autowired
    private RutinaSemanalEjerciciosRepository rutinaEjerciciosRepository;

    @Transactional
    public Rutina generarRutinaCompleta(Usuario usuario, String objetivo, String nivel) {
        // 1. Crear la cabecera de la Rutina
        Rutina rutina = new Rutina();
        rutina.setUsuario(usuario);
        rutina.setNombre("Plan NSCA - " + objetivo);
        rutina.setObjetivo(objetivo);
        rutina.setFechaCreacion(LocalDate.now());
        rutina.setEstado(true);

        // 2. Definir parámetros según estándares NSCA
        int series;
        String reps;
        int descanso;

        switch (objetivo.toLowerCase()) {
            case "masa muscular":
            case "hipertrofia":
                series = 4;
                reps = "8-12";
                descanso = 90; // segundos
                break;
            case "fuerza":
                series = 5;
                reps = "1-6";
                descanso = 180;
                break;
            case "resistencia":
            case "perdida de grasa":
                series = 3;
                reps = "15-20";
                descanso = 30;
                break;
            default:
                series = 3;
                reps = "10-12";
                descanso = 60;
                break;
        }

        rutina.setSeriesBase(series);
        rutina.setRepeticionesBase(reps);
        Rutina rutinaGuardada = rutinaRepository.save(rutina);

        // 3. Obtener ejercicios disponibles según el nivel del usuario
        List<Ejercicio> ejerciciosDisponibles = ejercicioRepository.findAll().stream()
                .filter(e -> e.getNivelDificultad().equalsIgnoreCase(nivel))
                .collect(Collectors.toList());

        // 4. Crear 3 días de entrenamiento (Lunes, Miércoles, Viernes)
        int[] diasEntrenamiento = {1, 3, 5};
        String[] tipos = {"Full Body A", "Full Body B", "Full Body C"};

        for (int i = 0; i < diasEntrenamiento.length; i++) {
            RutinaSemanal dia = new RutinaSemanal();
            dia.setRutina(rutinaGuardada);
            dia.setDiaSemana(diasEntrenamiento[i]);
            dia.setTipoEntrenamiento(tipos[i]);
            dia.setCompletado(false);
            RutinaSemanal diaGuardado = rutinaSemanalRepository.save(dia);

            // 5. Asignar 5 ejercicios a cada día de forma automática
            for (int j = 0; j < Math.min(5, ejerciciosDisponibles.size()); j++) {
                RutinaSemanalEjercicios detalle = new RutinaSemanalEjercicios();
                detalle.setRutinaSemanal(diaGuardado);
                detalle.setEjercicio(ejerciciosDisponibles.get(j));
                detalle.setSeries(series);
                detalle.setRepeticiones(reps);
                detalle.setDescanso_segundos(descanso);
                detalle.setOrden_ejercicio(j + 1);
                rutinaEjerciciosRepository.save(detalle);
            }
        }

        return rutinaGuardada;
    }
}