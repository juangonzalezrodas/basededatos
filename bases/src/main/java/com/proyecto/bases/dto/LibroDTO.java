package com.proyecto.bases.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibroDTO {
    private String id;
    private String titulo;
    private String autor;
    private String añoPublicacion;
    private String sinopsis;
    private byte[] portada;
    private String estadoLectura;
    private String genero;
    private LocalDate fechaSeleccion;
}