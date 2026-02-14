package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "grupos_musculares")
@Data
public class GrupoMuscular {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String descripcion;
    private String tipo;
    private boolean estado = true;
}