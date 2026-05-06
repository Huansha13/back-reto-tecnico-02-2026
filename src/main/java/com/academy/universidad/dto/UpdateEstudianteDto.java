package com.academy.universidad.dto;

import jakarta.validation.constraints.Email;
import lombok.Builder;

@Builder
public record UpdateEstudianteDto(
        String nombre,
        String apellidos,
        @Email String correoInstitucional
) {
}
