package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "perfiles_fisicos")
@Data
public class PerfilFisico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Double peso;
    private Integer altura;

    @Column(name = "nivelexperiencia")
    private String nivelExperiencia;

    private String objetivo;

    @Column(name = "metabolismobasal")
    private Integer metabolismoBasal;

    @Column(name = "fechamedicion")
    private LocalDate fechaMedicion;

    // Relación: Muchos perfiles pertenecen a un solo usuario
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
}