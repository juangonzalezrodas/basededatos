package com.proyecto.bases.mapper;

import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import com.proyecto.bases.dto.ForoDTO;
import com.proyecto.bases.model.ForosModel;

@Component
public class ForoMapper {

    public ForoDTO toDTO(ForosModel foro) {
        if (foro == null) {
            return null;
        }
        
        return new ForoDTO(
            foro.getId() != null ? foro.getId().toHexString() : null,
            foro.getCreadorId() != null ? foro.getCreadorId().toHexString() : null,
            foro.getTitulo(),
            foro.getDescripcion(),
            foro.getFechaCreacion(),
            foro.getEstaActivo()
        );
    }

    public ForosModel toEntity(ForoDTO foroDTO) {
        if (foroDTO == null) {
            return null;
        }
        
        ForosModel foro = new ForosModel();
        if (foroDTO.getId() != null && !foroDTO.getId().isEmpty()) {
            foro.setId(new ObjectId(foroDTO.getId()));
        }
        
        if (foroDTO.getCreadorId() != null && !foroDTO.getCreadorId().isEmpty()) {
            foro.setCreadorId(new ObjectId(foroDTO.getCreadorId()));
        }
        
        foro.setTitulo(foroDTO.getTitulo());
        foro.setDescripcion(foroDTO.getDescripcion());
        foro.setFechaCreacion(foroDTO.getFechaCreacion());
        foro.setEstaActivo(foroDTO.getEstaActivo());
        
        return foro;
    }
}