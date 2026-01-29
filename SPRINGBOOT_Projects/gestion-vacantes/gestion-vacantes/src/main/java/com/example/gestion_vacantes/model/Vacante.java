package com.example.gestion_vacantes.model;


import com.example.gestion_vacantes.model.enums.EstadoVacante;
import com.example.gestion_vacantes.model.enums.TipoTrabajo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad Vacante que representa una oferta de trabajo.
 */
@Entity
@Table(name = "vacantes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vacante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empleador_id", nullable = false)
    private Empleador empleador;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String requisitos;

    @Column(nullable = false, length = 100)
    private String ubicacion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TipoTrabajo tipoTrabajo;

    @Column(precision = 10, scale = 2)
    private BigDecimal salario;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime fechaPublicacion;

    private LocalDateTime fechaCierre;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoVacante estado = EstadoVacante.PUBLICADA;
}