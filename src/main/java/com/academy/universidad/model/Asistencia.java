package com.academy.universidad.model;

import com.academy.universidad.enums.EstadoAsistencia;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity()
@Table(
        name = "asistencias",
        // regla de “una por día por estudiante” a nivel BD.
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_asistencia_estudiante_fecha", columnNames = {"estudiante_id", "fecha"})
        }
)

public class Asistencia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoAsistencia estadoAsistencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    private Instant fechaRegistro;

    @PrePersist
    public void prePersist() {
        this.fechaRegistro = Instant.now();
    }
}
