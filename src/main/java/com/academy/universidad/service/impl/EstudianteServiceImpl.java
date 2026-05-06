package com.academy.universidad.service.impl;

import com.academy.universidad.dto.CreationEstudianteDto;
import com.academy.universidad.dto.EstudianteDto;
import com.academy.universidad.dto.UpdateEstudianteDto;
import com.academy.universidad.enums.EstadoEstudiante;
import com.academy.universidad.exception.ConflictException;
import com.academy.universidad.exception.NotFoundException;
import com.academy.universidad.model.Estudiante;
import com.academy.universidad.repository.EstudianteRepository;
import com.academy.universidad.service.EstudianteService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@AllArgsConstructor
@Transactional
public class EstudianteServiceImpl implements EstudianteService {
    private final EstudianteRepository estudianteRepository;


    @Transactional(readOnly = true)
    @Override
    public Page<EstudianteDto> listarEstudiantes(Pageable pageable) {
        return estudianteRepository.findAll(pageable)
                .map(item -> EstudianteDto.builder()
                        .codUniversitario(item.getCodUniversitario())
                        .nombre(item.getNombre())
                        .apellido(item.getApellidos())
                        .correoInstitucional(item.getCorreoInstitucional())
                        .build());
    }

    @Override
    public Long registrarEstudiante(CreationEstudianteDto dto) {
        if (estudianteRepository.existsByCodUniversitario(dto.codUniversitario())) {
            throw new ConflictException("Código universitario ya registrado");
        }

        if (estudianteRepository.existsByCorreoInstitucional(dto.correoInstitucional())) {
            throw new ConflictException("Correo institucional ya registrado");
        }

        Estudiante nuevo = Estudiante.builder()
                .codUniversitario(dto.codUniversitario())
                .nombre(dto.nombre())
                .apellidos(dto.apellidos())
                .correoInstitucional(dto.correoInstitucional())
                .estadoEstudiante(EstadoEstudiante.ACTIVO)
                .build();

        return estudianteRepository.save(nuevo).getId();
    }

    @Override
    public void editarEstudiante(Long id, UpdateEstudianteDto dto) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("No se encontró estudiante"));

        boolean correoInformado = Objects.nonNull(dto.correoInstitucional());
        boolean correoDuplicado = correoInformado &&
                estudianteRepository.existsByCorreoInstitucionalAndIdNot(dto.correoInstitucional(), id);

        if (correoDuplicado) {
            throw new ConflictException("Correo institucional ya registrado");
        }

        if (correoInformado) {
            estudiante.setCorreoInstitucional(dto.correoInstitucional());
        }

        if (Objects.nonNull(dto.nombre())) {
            estudiante.setNombre(dto.nombre());
        }

        if (Objects.nonNull(dto.apellidos())) {
            estudiante.setApellidos(dto.apellidos());
        }

        estudianteRepository.save(estudiante);
    }

    @Override
    public void eliminarLogico(Long id) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("No se encontró estudiante"));

        estudiante.setEstadoEstudiante(EstadoEstudiante.INACTIVO);
        estudianteRepository.save(estudiante);
    }
}
