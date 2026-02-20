package com.electrogym.rutinas_app.services;

import com.electrogym.rutinas_app.entities.*;
import com.electrogym.rutinas_app.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.List;

@Service
public class ProgresoService {

    @Autowired
    private SesionEntrenamientoRepository sesionRepository;
    @Autowired
    private DetalleSesionEjercicioRepository detalleRepository;

    public SesionEntrenamiento iniciarSesion(Usuario usuario, RutinaSemanal rutinaDia) {
        SesionEntrenamiento sesion = new SesionEntrenamiento();
        sesion.setUsuario(usuario);
        sesion.setRutinaSemanal(rutinaDia);
        sesion.setFechaInicio(LocalDateTime.now());
        return sesionRepository.save(sesion);
    }

    public DetalleSesionEjercicio registrarEjercicio(SesionEntrenamiento sesion, Ejercicio ejercicio, Double peso, Integer reps) {
        DetalleSesionEjercicio detalle = new DetalleSesionEjercicio();
        detalle.setSesion(sesion);
        detalle.setEjercicio(ejercicio);
        detalle.setPesoUtilizado(peso);
        detalle.setRepeticionesRealizadas(reps);
        return detalleRepository.save(detalle);
    }

    public SesionEntrenamiento finalizarSesion(Integer sesionId) {
        SesionEntrenamiento sesion = sesionRepository.findById(sesionId).orElseThrow();
        sesion.setFechaFin(LocalDateTime.now());

        long minutos = Duration.between(sesion.getFechaInicio(), sesion.getFechaFin()).toMinutes();
        sesion.setDuracionMinutos((int) minutos);

        return sesionRepository.save(sesion);
    }

    // Método para sugerir peso basado en la última vez que hizo el ejercicio
    public Double sugerirPeso(Integer usuarioId, Integer ejercicioId) {
        return detalleRepository.findFirstBySesionUsuarioIdAndEjercicioIdOrderBySesionFechaFinDesc(usuarioId, ejercicioId)
                .map(DetalleSesionEjercicio::getPesoUtilizado)
                .orElse(0.0); // Si es la primera vez, sugiere 0 o un peso base
    }
}