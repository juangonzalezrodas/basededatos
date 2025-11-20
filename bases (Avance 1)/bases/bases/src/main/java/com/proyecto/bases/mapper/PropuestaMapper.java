package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.PropuestaDTO;
import com.proyecto.bases.model.PropuestasModel;

import java.util.stream.Collectors;

@Component
public class PropuestaMapper {

    public PropuestaDTO toDTO(PropuestasModel propuesta) {
        if (propuesta == null) {
            return null;
        }
        
        return new PropuestaDTO(
            propuesta.getId() != null ? propuesta.getId().toHexString() : null,
            propuesta.getUsuarioId() != null ? propuesta.getUsuarioId().toHexString() : null,
            propuesta.getTitulo(),
            propuesta.getAutor(),
            propuesta.getDescripcion(),
            propuesta.getEstado(),
            propuesta.getVotos() != null ?
                propuesta.getVotos().stream()
                    .map(ObjectId::toHexString)
                    .collect(Collectors.toList()) : null
        );
    }

    public PropuestasModel toEntity(PropuestaDTO propuestaDTO) {
        if (propuestaDTO == null) {
            return null;
        }
        
        PropuestasModel propuesta = new PropuestasModel();
        if (propuestaDTO.getId() != null && !propuestaDTO.getId().isEmpty()) {
            propuesta.setId(new ObjectId(propuestaDTO.getId()));
        }
        
        if (propuestaDTO.getUsuarioId() != null && !propuestaDTO.getUsuarioId().isEmpty()) {
            propuesta.setUsuarioId(new ObjectId(propuestaDTO.getUsuarioId()));
        }
        
        propuesta.setTitulo(propuestaDTO.getTitulo());
        propuesta.setAutor(propuestaDTO.getAutor());
        propuesta.setDescripcion(propuestaDTO.getDescripcion());
        propuesta.setEstado(propuestaDTO.getEstado());
        
        if (propuestaDTO.getVotos() != null) {
            propuesta.setVotos(
                propuestaDTO.getVotos().stream()
                    .map(ObjectId::new)
                    .collect(Collectors.toList())
            );
        }
        
        return propuesta;
    }
}