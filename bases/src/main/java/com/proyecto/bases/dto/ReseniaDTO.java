package com.proyecto.bases.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReseniaDTO {
    private String id;
    private Integer calificacion;
    private String opinionEscrita;
    private String libroId;
    private String usuarioId;
    private List<ArchivoAdjuntoDTO> archivosAdjuntos;
    private List<String> votosUtiles;
}