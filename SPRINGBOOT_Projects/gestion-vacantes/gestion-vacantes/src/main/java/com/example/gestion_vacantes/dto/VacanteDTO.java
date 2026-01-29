package com.example.gestion_vacantes.dto;


import com.example.gestion_vacantes.model.enums.EstadoVacante;
import com.example.gestion_vacantes.model.enums.TipoTrabajo;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para crear y editar vacantes.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VacanteDTO {

    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 5, max = 200, message = "El título debe tener entre 5 y 200 caracteres")
    private String titulo;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 20, message = "La descripción debe tener al menos 20 caracteres")
    private String descripcion;

    @NotBlank(message = "Los requisitos son obligatorios")
    @Size(min = 10, message = "Los requisitos deben tener al menos 10 caracteres")
    private String requisitos;

    @NotBlank(message = "La ubicación es obligatoria")
    @Size(max = 100, message = "La ubicación no debe exceder 100 caracteres")
    private String ubicacion;

    @NotNull(message = "El tipo de trabajo es obligatorio")
    private TipoTrabajo tipoTrabajo;

    @NotNull(message = "El salario es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El salario debe ser mayor a 0")
    private BigDecimal salario;

    private EstadoVacante estado = EstadoVacante.PUBLICADA;
}
