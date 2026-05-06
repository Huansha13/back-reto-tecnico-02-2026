package com.academy.universidad.controller;

import com.academy.universidad.dto.CreationAsistenciaDto;
import com.academy.universidad.service.AsistenciaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/asistencia")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class AsistenciaController {
    private final AsistenciaService asistenciaService;

    @PostMapping()
    public ResponseEntity<Long> create(
            @Valid
            @RequestBody CreationAsistenciaDto asistencia
    ) {
        final var id = asistenciaService.create(asistencia);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(id);
    }
}
