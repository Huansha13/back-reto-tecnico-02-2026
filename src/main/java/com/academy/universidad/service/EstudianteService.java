package com.academy.universidad.service;

import com.academy.universidad.dto.CreationEstudianteDto;
import com.academy.universidad.dto.EstudianteDto;
import com.academy.universidad.dto.UpdateEstudianteDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EstudianteService {
    Page<EstudianteDto> listarEstudiantes(Pageable pageable);

    Long registrarEstudiante(CreationEstudianteDto estudiante);

    void editarEstudiante(Long id, UpdateEstudianteDto estudiante);

    void eliminarLogico(Long id);
}
