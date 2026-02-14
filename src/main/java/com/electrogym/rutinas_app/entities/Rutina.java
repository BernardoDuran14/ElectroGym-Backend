package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "rutinas")
@Data
public class Rutina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String objetivo;

    @Column(name = "seriesbase")
    private Integer seriesBase;

    @Column(name = "repeticionesbase")
    private String repeticionesBase;

    @Column(name = "fechacreacion")
    private LocalDate fechaCreacion;

    private boolean estado = true;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;
}