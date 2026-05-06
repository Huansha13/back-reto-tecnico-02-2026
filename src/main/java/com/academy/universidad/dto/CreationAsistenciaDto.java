package com.academy.universidad.dto;

import com.academy.universidad.enums.EstadoAsistencia;
import jakarta.validation.constraints.NotNull;

public record CreationAsistenciaDto(
        @NotNull Long idEstudiante,
        // @NotNull @Future LocalDate fecha,
        @NotNull EstadoAsistencia estado
) {
}
