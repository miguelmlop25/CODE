package com.example.gestion_vacantes.model;


import jakarta.persistence.*;
import lombok.*;

/**
 * Entidad Aspirante que extiende de Usuario.
 * Lombok: @EqualsAndHashCode(callSuper = true) asegura que los métodos equals/hashCode
 * consideren también los campos de la clase padre.
 */
@Entity
@Table(name = "aspirantes")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class Aspirante extends Usuario {

    @Column(columnDefinition = "TEXT")
    private String habilidades;
}