package com.electrogym.rutinas_app.controllers;

import com.electrogym.rutinas_app.entities.PerfilFisico;
import com.electrogym.rutinas_app.services.PerfilFisicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/perfiles")
@CrossOrigin(origins = "*")
public class PerfilFisicoController {

    @Autowired
    private PerfilFisicoService perfilService;

    @PostMapping
    public PerfilFisico crearPerfil(@RequestBody PerfilFisico perfil) {
        // Al guardar, el Service calculará automáticamente el Metabolismo Basal
        return perfilService.guardarPerfil(perfil);
    }
}