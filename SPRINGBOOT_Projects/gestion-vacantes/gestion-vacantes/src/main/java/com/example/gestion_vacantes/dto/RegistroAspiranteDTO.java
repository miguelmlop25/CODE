package com.example.gestion_vacantes.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * DTO para el registro de aspirantes.
 * Contiene validaciones para asegurar datos correctos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroAspiranteDTO {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Debe proporcionar un correo válido")
    private String correo;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String contrasena;

    @NotBlank(message = "Debe confirmar la contraseña")
    private String confirmarContrasena;

    @NotBlank(message = "Las habilidades son obligatorias")
    @Size(max = 1000, message = "Las habilidades no deben exceder 1000 caracteres")
    private String habilidades;
}