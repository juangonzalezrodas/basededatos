package com.proyecto.bases.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropuestaDTO {
    private String id;
    private String usuarioId;
    private String titulo;
    private String autor;
    private String descripcion;
    private String estado;
    private List<String> votos;
}