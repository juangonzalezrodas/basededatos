package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.RetoDTO;
import com.proyecto.bases.model.RetosModel;

import java.util.stream.Collectors;

@Component
public class RetoMapper {

    public RetoDTO toDTO(RetosModel reto) {
        if (reto == null) {
            return null;
        }
        
        return new RetoDTO(
            reto.getId() != null ? reto.getId().toHexString() : null,
            reto.getTitulo(),
            reto.getDescripcion(),
            reto.getFechaInicio(),
            reto.getFechaFinalizacion(),
            reto.getLibrosAsociados() != null ? 
                reto.getLibrosAsociados().stream()
                    .map(ObjectId::toHexString)
                    .collect(Collectors.toList()) : null
        );
    }

    public RetosModel toEntity(RetoDTO retoDTO) {
        if (retoDTO == null) {
            return null;
        }
        
        RetosModel reto = new RetosModel();
        if (retoDTO.getId() != null && !retoDTO.getId().isEmpty()) {
            reto.setId(new ObjectId(retoDTO.getId()));
        }
        reto.setTitulo(retoDTO.getTitulo());
        reto.setDescripcion(retoDTO.getDescripcion());
        reto.setFechaInicio(retoDTO.getFechaInicio());
        reto.setFechaFinalizacion(retoDTO.getFechaFinalizacion());
        
        if (retoDTO.getLibrosAsociados() != null) {
            reto.setLibrosAsociados(
                retoDTO.getLibrosAsociados().stream()
                    .map(ObjectId::new)
                    .collect(Collectors.toList())
            );
        }
        
        return reto;
    }
}