package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Table(name = "rutina_semanal")
@Data
public class RutinaSemanal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dia_semana", nullable = false)
    private Integer diaSemana; // 1=Lunes, 3=Miércoles, 5=Viernes

    @Column(name = "tipo_entrenamiento", nullable = false)
    private String tipoEntrenamiento;

    @Column(name = "orden_dia")
    private Integer ordenDia;

    private boolean completado = false;

    @ManyToOne
    @JoinColumn(name = "rutina_id", nullable = false)
    private Rutina rutina;

    // Relación inversa para poder ver los ejercicios de este día
    @OneToMany(mappedBy = "rutinaSemanal", cascade = CascadeType.ALL)
    private List<RutinaSemanalEjercicios> ejercicios;
}