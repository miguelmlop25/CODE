package com.example.reclutadores_v1.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data // Anotación de Lombok para generar getters, setters, toString, etc.
@Entity // Marca esta clase como una entidad JPA
public class Reclutador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "El nombre no puede estar vacío.")
    @Size(min = 3, max = 50, message = "El nombre debe tener entre 3 y 50 caracteres.")
    private String nombreCompleto;

    @NotEmpty(message = "La empresa no puede estar vacía.")
    private String empresa;

    @NotEmpty(message = "El email no puede estar vacío.")
    @Email(message = "Debe ser una dirección de correo electrónico válida.")
    private String email;

    @Size(max = 20, message = "El teléfono no puede tener más de 20 caracteres.")
    private String telefono;
}