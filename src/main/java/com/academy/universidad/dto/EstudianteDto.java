package com.academy.universidad.dto;

import lombok.Builder;

@Builder
public record EstudianteDto(
        String codUniversitario,
        String apellido,
        String nombre,
        String correoInstitucional
) {
}
