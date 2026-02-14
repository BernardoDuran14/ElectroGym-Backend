package com.electrogym.rutinas_app.services;

import com.electrogym.rutinas_app.entities.PerfilFisico;
import com.electrogym.rutinas_app.repositories.PerfilFisicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class PerfilFisicoService {

    @Autowired
    private PerfilFisicoRepository perfilRepository;

    public PerfilFisico guardarPerfil(PerfilFisico perfil) {
        // 1. Asignar fecha de medición automática
        perfil.setFechaMedicion(LocalDate.now());

        // 2. Calcular Metabolismo Basal (TMB) simplificado
        // Nota: Para algo exacto necesitamos la edad, por ahora usaremos una base estándar:
        // Hombres: 66 + (13.7 × peso) + (5 × altura_cm) - (6.8 × edad)
        // Como no tenemos edad en esta tabla aún, haremos un cálculo base:
        double tmb = (10 * perfil.getPeso()) + (6.25 * perfil.getAltura()) - 500;

        perfil.setMetabolismoBasal((int) tmb);

        return perfilRepository.save(perfil);
    }
}