package com.electrogym.rutinas_app.entities;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "usuarios")
@Data
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    private String nombre;
    private String genero;

    @Column(name = "fecharegistro")
    private LocalDate fechaRegistro;

    private boolean estado = true;
}