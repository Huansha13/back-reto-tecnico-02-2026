package com.academy.universidad.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreationEstudianteDto(
        @NotBlank String codUniversitario,
        @NotBlank String nombre,
        @NotBlank String apellidos,
        @NotBlank @Email String correoInstitucional
) {
}
