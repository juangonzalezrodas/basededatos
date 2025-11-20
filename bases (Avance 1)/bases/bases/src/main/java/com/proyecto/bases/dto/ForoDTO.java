package com.proyecto.bases.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ForoDTO {
    private String id;
    private String creadorId;
    private String titulo;
    private String descripcion;
    private LocalDate fechaCreacion;
    private Boolean estaActivo;
}