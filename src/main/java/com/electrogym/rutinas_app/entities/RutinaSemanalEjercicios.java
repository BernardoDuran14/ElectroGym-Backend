package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "rutina_semanal_ejercicios")
@Data
public class RutinaSemanalEjercicios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relación con el día de la rutina (RutinaSemanal)
    @ManyToOne
    @JoinColumn(name = "rutina_semanal_id", nullable = false)
    private RutinaSemanal rutinaSemanal;

    // Relación con el ejercicio del catálogo
    @ManyToOne
    @JoinColumn(name = "ejercicio_id", nullable = false)
    private Ejercicio ejercicio;

    @Column(nullable = false)
    private Integer series;

    @Column(nullable = false, length = 100)
    private String repeticiones;

    @Column(name = "descanso_segundos")
    private Integer descanso_segundos;

    @Column(name = "orden_ejercicio", nullable = false)
    private Integer orden_ejercicio;
}