package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.InscripcionDTO;
import com.proyecto.bases.model.InscripcionesModel;

@Component
public class InscripcionMapper {

    public InscripcionDTO toDTO(InscripcionesModel inscripcion) {
        if (inscripcion == null) {
            return null;
        }
        
        return new InscripcionDTO(
            inscripcion.getId() != null ? inscripcion.getId().toHexString() : null,
            inscripcion.getUsuarioId() != null ? inscripcion.getUsuarioId().toHexString() : null,
            inscripcion.getRetoId() != null ? inscripcion.getRetoId().toHexString() : null,
            inscripcion.getProgreso(),
            inscripcion.getFechaInscripcion()
        );
    }

    public InscripcionesModel toEntity(InscripcionDTO inscripcionDTO) {
        if (inscripcionDTO == null) {
            return null;
        }
        
        InscripcionesModel inscripcion = new InscripcionesModel();
        if (inscripcionDTO.getId() != null && !inscripcionDTO.getId().isEmpty()) {
            inscripcion.setId(new ObjectId(inscripcionDTO.getId()));
        }
        
        if (inscripcionDTO.getUsuarioId() != null && !inscripcionDTO.getUsuarioId().isEmpty()) {
            inscripcion.setUsuarioId(new ObjectId(inscripcionDTO.getUsuarioId()));
        }
        
        if (inscripcionDTO.getRetoId() != null && !inscripcionDTO.getRetoId().isEmpty()) {
            inscripcion.setRetoId(new ObjectId(inscripcionDTO.getRetoId()));
        }
        
        inscripcion.setProgreso(inscripcionDTO.getProgreso());
        inscripcion.setFechaInscripcion(inscripcionDTO.getFechaInscripcion());
        
        return inscripcion;
    }
}