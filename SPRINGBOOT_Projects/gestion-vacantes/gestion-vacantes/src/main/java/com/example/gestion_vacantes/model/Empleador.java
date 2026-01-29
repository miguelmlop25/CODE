package com.example.gestion_vacantes.model;


import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad Empleador que extiende de Usuario.
 */
@Entity
@Table(name = "empleadores")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Empleador extends Usuario {

    @Column(nullable = false, length = 200)
    private String empresa;
}