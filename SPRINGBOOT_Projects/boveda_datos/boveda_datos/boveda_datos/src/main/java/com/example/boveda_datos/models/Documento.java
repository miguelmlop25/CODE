package com.example.boveda_datos.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import lombok.*;


@Entity
@Table(name = "documentos")
@Getter
@Setter
@NoArgsConstructor
public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    //@Column(nullable = false)
    private String nombre;

    //@Column(nullable = false)
    private String archivo;

    @Size(max = 500)
    private String descripcion;

    //@Column(length = 500)
    //private String descripcion;


    @NotBlank
    private String tipo; // Ej: "PDF", "Word", etc.

    private LocalDateTime fechaSubida = LocalDateTime.now();
    //private LocalDateTime fechaSubida;

    private boolean activo = true;

    @ManyToOne
    @JoinColumn(name = "proyecto_id")
    private Proyecto proyecto;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario autor;
}
