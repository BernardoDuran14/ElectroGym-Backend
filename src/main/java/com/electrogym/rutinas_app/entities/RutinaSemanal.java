package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "rutina_semanal")
@Data
public class RutinaSemanal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dia_semana")
    private Integer diaSemana; // 1 a 7

    @Column(name = "tipo_entrenamiento")
    private String tipoEntrenamiento;

    private boolean completado = false;

    @ManyToOne
    @JoinColumn(name = "rutina_id")
    private Rutina rutina;
}