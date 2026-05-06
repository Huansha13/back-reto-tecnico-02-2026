package com.academy.universidad.repository;

import com.academy.universidad.model.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Long> {
    boolean existsByEstudianteIdAndFecha(Long id, LocalDate fecha);
}
