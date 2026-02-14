package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "ejercicios")
@Data
public class Ejercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String descripcion;

    @Column(name = "nivel_dificultad")
    private String nivelDificultad;

    @Column(name = "equipo_requerido")
    private String equipoRequerido;

    @Column(name = "video_url")
    private String videoUrl;

    private boolean estado = true;
}