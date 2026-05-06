package com.academy.universidad.controller;

import com.academy.universidad.dto.CreationEstudianteDto;
import com.academy.universidad.dto.EstudianteDto;
import com.academy.universidad.dto.UpdateEstudianteDto;
import com.academy.universidad.service.EstudianteService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = {"https://uni-front.huansha.win"})
@AllArgsConstructor
public class EstudianteController {
    private final EstudianteService estudianteService;

    @GetMapping
    public ResponseEntity<Page<EstudianteDto>> getAll(Pageable pageable) {
        return ResponseEntity.ok(estudianteService.listarEstudiantes(pageable));
    }

    @PostMapping
    public ResponseEntity<Long> create(
            @Valid
            @RequestBody CreationEstudianteDto estudiante
    ){
        final var id = estudianteService.registrarEstudiante(estudiante);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(id);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> update(
            @PathVariable Long id,
            @Valid
            @RequestBody UpdateEstudianteDto estudiante
            ) {
        estudianteService.editarEstudiante(id, estudiante);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        estudianteService.eliminarLogico(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
}
