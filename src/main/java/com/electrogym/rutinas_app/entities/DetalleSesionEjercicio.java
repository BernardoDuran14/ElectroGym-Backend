package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "detalle_sesion_ejercicios")
@Data
public class DetalleSesionEjercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "sesion_id")
    private SesionEntrenamiento sesion;

    @ManyToOne
    @JoinColumn(name = "ejercicio_id")
    private Ejercicio ejercicio;

    private Integer seriesRealizadas;
    private Integer repeticionesRealizadas;
    private Double pesoUtilizado; // El peso real que el usuario ingresó
}