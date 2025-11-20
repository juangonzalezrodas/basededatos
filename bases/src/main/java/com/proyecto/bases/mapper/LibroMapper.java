package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.LibroDTO;
import com.proyecto.bases.model.LibrosModel;

@Component
public class LibroMapper {

    public LibroDTO toDTO(LibrosModel libro) {
        if (libro == null) {
            return null;
        }
        
        return new LibroDTO(
            libro.getId() != null ? libro.getId().toHexString() : null,
            libro.getTitulo(),
            libro.getAutor(),
            libro.getAñoPublicacion(),
            libro.getSinopsis(),
            libro.getPortada(),
            libro.getEstadoLectura(),
            libro.getGenero(),
            libro.getFechaSeleccion()
        );
    }

    public LibrosModel toEntity(LibroDTO libroDTO) {
        if (libroDTO == null) {
            return null;
        }
        
        LibrosModel libro = new LibrosModel();
        if (libroDTO.getId() != null && !libroDTO.getId().isEmpty()) {
            libro.setId(new ObjectId(libroDTO.getId()));
        }
        libro.setTitulo(libroDTO.getTitulo());
        libro.setAutor(libroDTO.getAutor());
        libro.setAñoPublicacion(libroDTO.getAñoPublicacion());
        libro.setSinopsis(libroDTO.getSinopsis());
        libro.setPortada(libroDTO.getPortada());
        libro.setEstadoLectura(libroDTO.getEstadoLectura());
        libro.setGenero(libroDTO.getGenero());
        libro.setFechaSeleccion(libroDTO.getFechaSeleccion());
        
        return libro;
    }
}