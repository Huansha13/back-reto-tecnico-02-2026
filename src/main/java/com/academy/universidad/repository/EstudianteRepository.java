package com.academy.universidad.repository;

import com.academy.universidad.enums.EstadoEstudiante;
import com.academy.universidad.model.Estudiante;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    boolean existsByCodUniversitario(@NotBlank String codUniversitario);

    boolean existsByCorreoInstitucional(String correoInstitucional);

    // ¿Existe ese correo en otro estudiante distinto al que estoy editando?
    boolean existsByCorreoInstitucionalAndIdNot(String correoInstitucional, Long id);

    Optional<Estudiante> findByIdAndEstadoEstudiante(Long id, EstadoEstudiante estado);
}
