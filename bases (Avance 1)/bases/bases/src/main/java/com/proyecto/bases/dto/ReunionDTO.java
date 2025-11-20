package com.proyecto.bases.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReunionDTO {
    private String id;
    private LocalDate fechaHora;
    private String modalidad;
    private String lugarEnlace;
    private List<String> listaAsistentes;
    private List<ArchivoAdjuntoDTO> archivosAdjuntos;
    private String libroDiscutido;
}