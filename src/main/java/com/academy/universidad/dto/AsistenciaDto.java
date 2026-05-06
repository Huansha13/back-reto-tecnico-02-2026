package com.academy.universidad.dto;

import com.academy.universidad.enums.EstadoAsistencia;

import java.time.LocalDate;

public record AsistenciaDto(
        LocalDate fecha,
        EstadoAsistencia estadoAsistencia
) {
}
