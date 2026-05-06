package com.academy.universidad.service.impl;

import com.academy.universidad.dto.CreationAsistenciaDto;
import com.academy.universidad.enums.EstadoEstudiante;
import com.academy.universidad.exception.ConflictException;
import com.academy.universidad.model.Asistencia;
import com.academy.universidad.repository.AsistenciaRepository;
import com.academy.universidad.repository.EstudianteRepository;
import com.academy.universidad.service.AsistenciaService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@AllArgsConstructor
@Transactional
public class AsistenciaServiceImpl implements AsistenciaService {
    private AsistenciaRepository asistenciaRepository;
    private EstudianteRepository estudianteRepository;

    /**
     * isBefore(fecha) → retorna true si esta fecha es anterior a la fecha comparada
     * isAfter(fecha)  → retorna true si esta fecha es posterior a la fecha comparada
     * isEqual(fecha)  → retorna true si ambas fechas son iguales
     */

    @Override
    public Long create(CreationAsistenciaDto asistencia) {
        LocalDate fecha = LocalDate.now();

        final var asistenciaRegistrada = asistenciaRepository
                .existsByEstudianteIdAndFecha(asistencia.idEstudiante(), fecha);
        if (asistenciaRegistrada) {
            throw new ConflictException("La asistencia ya fue registrada");
        }

        /* No va por que la fecha es por back
        if (fecha.isAfter(LocalDate.now())) {
            throw new ConflictException("No se permite registrar asistencias con fechas futuras");
        }*/

        final var estudiante = estudianteRepository
                .findByIdAndEstadoEstudiante(asistencia.idEstudiante(), EstadoEstudiante.ACTIVO)
                .orElseThrow(() -> new ConflictException("El estudiante no esta activo"));

        Asistencia newAsistencia = Asistencia
                .builder()
                .fecha(fecha)
                .estadoAsistencia(asistencia.estado())
                .estudiante(estudiante)
                .build();

        return this.asistenciaRepository
                .save(newAsistencia)
                .getId();
    }
}
