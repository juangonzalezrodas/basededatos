package com.proyecto.bases.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InscripcionDTO {
    private String id;
    private String usuarioId;
    private String retoId;
    private Double progreso;
    private LocalDate fechaInscripcion;
}